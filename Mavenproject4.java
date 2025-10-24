package com.mycompany.mavenproject4;
import java.util.Scanner;

public class Mavenproject4 {

    int balance = 0;

    void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            System.out.println("Invalid withdraw amount!");
        }
    }

    void checkBalance() {
        System.out.println("Your Balance = " + balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Mavenproject4 atm = new Mavenproject4();

        String pin = "";
        // Step 1: Set PIN by user with validation
        while (true) {
            System.out.print("Set your 4-digit PIN: ");
            pin = sc.next();

            if (pin.matches("\\d{4}")) { // exactly 4 digits
                System.out.println("PIN set successfully!");
                break;
            } else {
                System.out.println("Invalid PIN! PIN must be exactly 4 digits (0-9). Try again.");
            }
        }

        boolean loggedIn = false;
        // Step 2: User tries to login with the set PIN, max 3 attempts
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter PIN to login: ");
            String enteredPin = sc.next();

            if (enteredPin.equals(pin)) {
                loggedIn = true;
                break;
            } else {
                System.out.println("Wrong PIN! Attempts left: " + (3 - i));
            }
        }

        if (!loggedIn) {
            System.out.println("Account locked due to 3 wrong attempts.");
            sc.close();
            return;
        }

        // Step 3: ATM menu
        while (true) {
            System.out.println("\nATM Menu:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            // Check if input is an integer to avoid InputMismatchException
            if (!sc.hasNextInt()) {
                System.out.println("Invalid choice! Please enter a number between 1 and 4.");
                sc.next(); // consume invalid input
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    if (sc.hasNextInt()) {
                        int dep = sc.nextInt();
                        atm.deposit(dep);
                    } else {
                        System.out.println("Invalid amount! Must be a number.");
                        sc.next(); // consume invalid input
                    }
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    if (sc.hasNextInt()) {
                        int wd = sc.nextInt();
                        atm.withdraw(wd);
                    } else {
                        System.out.println("Invalid amount! Must be a number.");
                        sc.next(); // consume invalid input
                    }
                    break;
                case 3:
                    atm.checkBalance();
                    break;
                case 4:
                    System.out.println("Thank you for using ATM. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please select between 1 and 4.");
            }
        }
    }
}