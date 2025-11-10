package com.banking;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

public class Bank {
    private final Map<String, Account> accounts;
    private final Random random;

    public Bank() {
        this.accounts = new HashMap<>();
        this.random = new Random();
    }


    public String createAccount(String name) throws InvalidNameException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("Name cannot be empty.");
        }

        String accountId = generateAccountId(name);
        while (accounts.containsKey(accountId)) {
            accountId = generateAccountId(name);
        }

        Account newAccount = new Account(accountId, name.trim());
        accounts.put(accountId, newAccount);
        return accountId;
    }


    private String generateAccountId(String name) {
        String initials = name.trim().length() > 1 ?
                name.trim().substring(0, 2).toUpperCase() :
                name.trim().toUpperCase() + "X";

        int randoNum = 1000 + random.nextInt(9000); // 4-digit number
        return initials + randoNum;
    }


    public Account getAccount(String accountNumber) throws AccountNotFoundException {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException("Account not found: " + accountNumber);
        }
        return account;
    }


    public void transfer(String fromAccountNum, String toAccountNum, double amount)
            throws AccountNotFoundException, InsufficientBalanceException, InvalidAmountException {

        Account fromAccount = getAccount(fromAccountNum);
        Account toAccount = getAccount(toAccountNum);

        Object lock1 = fromAccountNum.compareTo(toAccountNum) < 0 ? fromAccount : toAccount;
        Object lock2 = fromAccountNum.compareTo(toAccountNum) < 0 ? toAccount : fromAccount;

        synchronized (lock1) {
            synchronized (lock2) {
                fromAccount.withdraw(amount);
                try {
                    toAccount.deposit(amount);
                } catch (InvalidAmountException e) {
                    fromAccount.deposit(amount);
                    throw e;
                }
            }
        }
        System.out.println("Transfer successful.");
    }


    public List<Account> findAccountsByName(String name) {
        return accounts.values().stream()
                .filter(acc -> acc.getAccountHolderName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }
}