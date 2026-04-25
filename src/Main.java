import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // ⚠️ Loop ke bahar rakho
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.println("Enter your age:");
                int no = sc.nextInt();
                validInput = true; // valid input mila

                if (no >= 18) {
                    System.out.println("Eligible for vote");
                } else {
                    System.out.println("Not eligible for vote");
                }

            } catch (InputMismatchException e) {
                sc.nextLine(); // ⚠️ Buffer clear karo
                try {
                    throw new CustomException("❌ Invalid Input! Please enter a valid number.");
                } catch (CustomException ce) {
                    System.out.println("Error: " + ce.getMessage());
                }
            }
        }
        sc.close(); // Loop ke baad close karo
    }

    public static class CustomException extends RuntimeException {
        public CustomException(String msg) {
            super(msg);
        }
    }
}