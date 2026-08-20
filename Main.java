package javalearn; // Keeps the class inside javalearn package

import java.util.Scanner; // Reads menu input

public class SplitwiseApp { // Main Splitwise class

    public static void main(String[] args) { // Program starts here

        System.out.println("=== Splitwise Console Backend ==="); // Heading
        System.out.println(); // Blank line

        String expenseDescription = "Dinner"; // Expense description
        double totalAmount = 1200.0; // Total expense
        int numberOfPeople = 4; // Number of people

        double individualShare = totalAmount / numberOfPeople; // Calculates share

        final int ADD_EXPENSE = 1; // Menu constant
        final int VIEW_EXPENSES = 2; // Menu constant
        final int EXIT = 3; // Menu constant

        Scanner scanner = new Scanner(System.in); // Creates Scanner

        int choice = 0; // Stores menu choice

        while (choice != EXIT) { // Repeats until Exit

            System.out.println("=== Splitwise Console Backend ==="); // Menu heading
            System.out.println("1. Add expense"); // Option 1
            System.out.println("2. View expenses"); // Option 2
            System.out.println("3. Exit"); // Option 3
            System.out.print("Enter choice: "); // Gets choice

            if (scanner.hasNextInt()) { // Checks for integer input

                choice = scanner.nextInt(); // Reads choice

                switch (choice) { // Handles menu choice

                    case ADD_EXPENSE -> // Add expense
                            System.out.println("Expense recorded: " + expenseDescription);

                    case VIEW_EXPENSES -> { // View expense
                        System.out.println("Expense description: " + expenseDescription);
                        System.out.println("Total amount: " + totalAmount);
                        System.out.println("Number of people: " + numberOfPeople);
                        System.out.println("Each person should pay: " + individualShare);
                    }

                    case EXIT -> // Exit
                            System.out.println("Exiting...");

                    default -> // Invalid choice
                            System.out.println("Invalid choice.");
                }

            } else { // Handles non-integer input

                System.out.println("Invalid input. Enter a number."); // Error message
                scanner.next(); // Removes invalid input
            }

            System.out.println(); // Blank line
        }

        System.out.println("Goodbye! Thank you for using Splitwise Console Backend."); // Final message

        scanner.close(); // Closes Scanner
    }
}