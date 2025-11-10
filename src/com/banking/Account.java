package com.banking;

public class Account {

    private String accountNumber;
    private String accountHolderName;
    private double balance;


    public Account() {
    }


    public Account(String accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0; // Initial balance is zero
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }


    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }


    public void setBalance(double balance) {
        this.balance = balance;
    }


    public synchronized void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be positive.");
        }
        this.balance += amount;
        System.out.println("Deposited: " + amount + ". New balance: " + this.balance);
    }

    public synchronized void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be positive.");
        }
        if (amount > this.balance) {
            throw new InsufficientBalanceException("Insufficient funds. Available balance: " + this.balance);
        }
        this.balance -= amount;
        System.out.println("Withdrew: " + amount + ". New balance: " + this.balance);
    }

    @Override
    public String toString() {
        return "Account Details:\n" +
                "  Account Number: " + accountNumber + '\n' +
                "  Holder Name: " + accountHolderName + '\n' +
                "  Balance: " + String.format("%.2f", balance);
    }
}