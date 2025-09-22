import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {

    // --- Basic operations (double versions) ---
    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    // division with check performed in caller to handle divide-by-zero gracefully
    public static double divide(double a, double b) {
        return a / b;
    }

    // --- Method overloading examples (int versions) ---
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        return a / b; // caller must ensure b != 0
    }

    // --- Main: console UI and loop ---
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Java Console Calculator ===");

        boolean running = true;
        while (running) {
            System.out.println("\nChoose an operation:");
            System.out.println("1) Add");
            System.out.println("2) Subtract");
            System.out.println("3) Multiply");
            System.out.println("4) Divide");
            System.out.println("5) Exit");
            System.out.print("Enter choice (1-5): ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException ime) {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                sc.nextLine(); // clear bad token
                continue;
            }

            if (choice == 5) {
                running = false;
                System.out.println("Exiting calculator. Goodbye!");
                break;
            }

            // Ask whether user wants integer or decimal calculation
            System.out.print("Use integers? (y/n): ");
            char intChoice = 'n';
            try {
                intChoice = sc.next().toLowerCase().charAt(0);
            } catch (Exception e) {
                sc.nextLine();
            }

            try {
                if (intChoice == 'y') {
                    System.out.print("Enter first integer: ");
                    int a = sc.nextInt();
                    System.out.print("Enter second integer: ");
                    int b = sc.nextInt();

                    switch (choice) {
                        case 1 -> System.out.println("Result: " + add(a, b));
                        case 2 -> System.out.println("Result: " + subtract(a, b));
                        case 3 -> System.out.println("Result: " + multiply(a, b));
                        case 4 -> {
                            if (b == 0) {
                                System.out.println("Error: Division by zero is not allowed.");
                            } else {
                                System.out.println("Result: " + divide(a, b));
                            }
                        }
                        default -> System.out.println("Invalid choice. Please enter 1-5.");
                    }

                } else { // use double
                    System.out.print("Enter first number (can be decimal): ");
                    double a = sc.nextDouble();
                    System.out.print("Enter second number (can be decimal): ");
                    double b = sc.nextDouble();

                    switch (choice) {
                        case 1 -> System.out.println("Result: " + add(a, b));
                        case 2 -> System.out.println("Result: " + subtract(a, b));
                        case 3 -> System.out.println("Result: " + multiply(a, b));
                        case 4 -> {
                            if (b == 0.0) {
                                System.out.println("Error: Division by zero is not allowed.");
                            } else {
                                System.out.println("Result: " + divide(a, b));
                            }
                        }
                        default -> System.out.println("Invalid choice. Please enter 1-5.");
                    }
                }
            } catch (InputMismatchException ime) {
                System.out.println("Invalid number input. Please try again.");
                sc.nextLine(); // clear bad token
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }

        sc.close();
    }
}
