package com.banking;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BankingApp {
    private final Bank bank;
    private final Scanner scanner;

    public BankingApp() {
        this.bank = new Bank();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        BankingApp app = new BankingApp();
        try {
            app.run();
        } finally {
            app.scanner.close();
            System.out.println("Application closed.");
        }
    }

    public void run() {
        while (true) {
            printMainMenu();
            int choice = getUserIntInput();

            switch (choice) {
                case 1:
                    handleCreateAccount();
                    break;
                case 2:
                    handleAccountOperations();
                    break;
                case 3:
                    System.out.println("Thank you for using the banking system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 3.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Create a new account");
        System.out.println("2. Perform operations on an existing account");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    private void handleCreateAccount() {
        try {
            System.out.print("Enter your full name: ");
            String name = scanner.nextLine();
            String accountId = bank.createAccount(name);
            System.out.println("Account created successfully!");
            System.out.println("Your new Account Number is: " + accountId);
        } catch (InvalidNameException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void handleAccountOperations() {
        try {
            System.out.print("Enter your account number: ");
            String accountNum = scanner.nextLine();
            Account account = bank.getAccount(accountNum);

            runAccountMenu(account);

        } catch (AccountNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void runAccountMenu(Account account) {
        while (true) {
            printAccountMenu(account.getAccountHolderName());
            int choice = getUserIntInput();

            switch (choice) {
                case 1:
                    handleDeposit(account);
                    break;
                case 2:
                    handleWithdraw(account);
                    break;
                case 3:
                    handleTransfer(account);
                    break;
                case 4:
                    System.out.println(account); // Uses toString()
                    break;
                case 5:
                    System.out.println("Returning to main menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
    }

    private void printAccountMenu(String name) {
        System.out.println("\n--- Account Menu (User: " + name + ") ---");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Transfer");
        System.out.println("4. Show Balance");
        System.out.println("5. Return to Main Menu");
        System.out.print("Enter your choice: ");
    }

    private void handleDeposit(Account account) {
        try {
            System.out.print("Enter amount to deposit: ");
            double amount = getUserDoubleInput();
            account.deposit(amount);
        } catch (InvalidAmountException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void handleWithdraw(Account account) {
        try {
            System.out.print("Enter amount to withdraw: ");
            double amount = getUserDoubleInput();
            account.withdraw(amount);
        } catch (InvalidAmountException | InsufficientBalanceException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void handleTransfer(Account fromAccount) {
        try {
            System.out.print("Enter destination account number: ");
            String toAccountNum = scanner.nextLine();
            System.out.print("Enter amount to transfer: ");
            double amount = getUserDoubleInput();

            bank.transfer(fromAccount.getAccountNumber(), toAccountNum, amount);

        } catch (AccountNotFoundException | InsufficientBalanceException | InvalidAmountException e) {
            System.err.println("Transfer Failed: " + e.getMessage());
        }
    }

    private int getUserIntInput() {
        try {
            int input = scanner.nextInt();
            scanner.nextLine();
            return input;
        } catch (InputMismatchException e) {
            System.err.println("Invalid input. Please enter a number.");
            scanner.nextLine();
            return -1;
        }
    }

    private double getUserDoubleInput() {
        try {
            double input = scanner.nextDouble();
            scanner.nextLine(); // Consume the newline
            return input;
        } catch (InputMismatchException e) {
            System.err.println("Invalid input. Please enter a number.");
            scanner.nextLine(); // Clear the bad input
            return -1.0; // Return an invalid amount
        }
    }
}