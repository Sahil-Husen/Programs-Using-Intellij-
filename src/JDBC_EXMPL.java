import java.sql.*;

public class JDBC_EXMPL {
    static Connection conn = null; // ✅ class level conn

    public static void main(String[] args) {
        createDBConnection("emp.db");
        createTable("details");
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

        String createTbl = "CREATE TABLE IF NOT EXISTS " + tableName +" (id INT PRIMARY KEY, " +"name VARCHAR(20), " + "salary DOUBLE)";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createTbl);
            System.out.println("✅ Table '" + tableName + "' Created Successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Failed to Create Table: " + e.getMessage());
        }
    }
}