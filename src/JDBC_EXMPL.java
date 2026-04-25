import java.sql.*;

public class JDBC_EXMPL {
    static Connection conn = null; // ✅ class level conn

    public static void main(String[] args) {
        createDBConnection("emp.db");
//        createTable("details");
//        insertData("details", 102, "Kaleem", 500000);
//        fetchData("details");
//        updateTable("details",102,"id","101");
        fetchData("details");
    }

    static void createDBConnection(String dbName) {
        try {

            conn = DriverManager.getConnection("jdbc:sqlite:" + dbName);

            if (conn != null) {
                System.out.println("✅ DB Connection Successful!");
            } else {
                System.out.println("❌ Failed DB Connection!");
            }

        } catch (SQLException e) {
            System.out.println("❌ Exception: " + e.getMessage());
        }
    }

    static void createTable(String tableName) {

        // ✅ conn null check
        if (conn == null) {
            System.out.println("❌ Connection is null! Pehle connect karo.");
            return;
        }

        // ✅ Table name validate karo
        if (!tableName.matches("[a-zA-Z_][a-zA-Z0-9_]*")) {
            System.out.println("❌ Invalid Table Name!");
            return;
        }

        String createTbl = "CREATE TABLE IF NOT EXISTS " + tableName + " (id INTEGER PRIMARY KEY, " + // ✅ INT → INTEGER
                "name VARCHAR(20), " + "salary DOUBLE)";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createTbl);
            System.out.println("✅ Table '" + tableName + "' Created Successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Failed to Create Table: " + e.getMessage());
        }
    }

    static void insertData(String tableName, int id, String name, double salary) {
        String query = " INSERT INTO " + tableName + " (id, name, salary) VALUES (?,?,?) ";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.setDouble(3, salary);

            int row = pstmt.executeUpdate();
            if (row > 0) {
                System.out.println("Data is inserted");
            }

        } catch (SQLException e) {
            System.out.println("Insertion of data failed: " + e.getMessage());
        }
    }

    static void fetchData(String tableName) {

        if (conn == null) {
            System.out.println("Connection Not Established");
            return;
        }

        String query = "SELECT * FROM " + tableName;
        try {

            Statement stmt = conn.createStatement();
            ResultSet r = stmt.executeQuery(query);
            System.out.println("-----------------------------------");
            System.out.println("ID  | Name        | Salary");
            System.out.println("-----------------------------------");
            boolean hasData = false;
            while (r.next()) {
                hasData = true;
                int id = r.getInt("id");
                String name = r.getString("name");
                double salary = r.getDouble("salary");
                System.out.printf("%-4d| %-12s| %.2f%n", id, name, salary);

            }
        } catch (SQLException e) {
            System.out.println("exception : " + e.getMessage());
        }
    }

    static void dropTable(String tableName) {
        String query = "DROP TABLE IF EXISTS " + tableName;
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(query);
            System.out.println("Table Dropped");

        } catch (SQLException e) {
            System.out.println("Drop Failed : " + e.getMessage());
        }
    }

    // update details set id = 101 where id = 101;
    static void updateTable(String tableName, int id, String columnName, Object newValue) {
        if (conn == null) {
            System.out.println("Connection is not Established");
            return;
        }

        if (!columnName.equals("name") && !columnName.equals("id") && !columnName.equals("salary")) {
            System.out.println("Invalid Column : " + columnName);
            return;
        }

        String query = "UPDATE " + tableName + " SET " + columnName + " = ? WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query);) {
            if (newValue instanceof String) {
                pstmt.setString(1, (String) newValue);
            } else if (newValue instanceof Double) {
                pstmt.setDouble(1, (Double) newValue);
            } else if (newValue instanceof Integer) {
                pstmt.setInt(1, (Integer) newValue);
            }

            pstmt.setInt(2, id);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ '" + columnName + "' Updated Successfully!");
            } else {
                System.out.println("⚠️ No record found with id=" + id);
            }
        } catch (SQLException e) {
            System.out.println("❌ Update Failed: " + e.getMessage());
        }


    }


}