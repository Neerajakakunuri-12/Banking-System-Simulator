package com.banking;

public class ConcurrentTest {

    public static void main(String[] args) {
        System.out.println("Starting concurrent test...");
        Account testAccount = new Account("CONCURRENT1", "Test User");

        try {
            testAccount.deposit(10000);
        } catch (InvalidAmountException e) {
            e.printStackTrace();
        }
        System.out.println("Initial balance: " + testAccount.getBalance());

        Runnable depositTask = () -> {
            for (int i = 0; i < 100; i++) {
                try {
                    testAccount.deposit(10);
                } catch (InvalidAmountException e) {
                    e.printStackTrace();
                }
            }
        };

        Runnable withdrawTask = () -> {
            for (int i = 0; i < 100; i++) {
                try {
                    testAccount.withdraw(10);
                } catch (InvalidAmountException | InsufficientBalanceException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread t1 = new Thread(depositTask);
        Thread t2 = new Thread(withdrawTask);
        Thread t3 = new Thread(depositTask);
        Thread t4 = new Thread(withdrawTask);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Test finished.");
        System.out.println("Final Balance: " + testAccount.getBalance());
        System.out.println("Expected Balance: 10000.0");

        if (testAccount.getBalance() == 10000.0) {
            System.out.println("SUCCESS: Synchronization works!");
        } else {
            System.out.println("FAILURE: Race condition detected!");
        }
    }
}