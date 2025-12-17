package com.banking;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Account implements AccountService {
    private List<Transaction> transactions;
    private int balance;

    public Account() {
        this.transactions = new ArrayList<>();
        this.balance = 0;
    }

    @Override
    public void deposit(int amount) {
        deposit(amount, LocalDate.now());
    }

    public void deposit(int amount, LocalDate date) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }

        this.balance += amount;
        transactions.add(new Transaction(date,amount,TransactionType.DEPOSIT,balance));
    }

    @Override
    public void withdraw(int amount) {
        withdraw(amount,LocalDate.now());
    }

    public void withdraw(int amount, LocalDate date) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds. Current balance: " + balance);
        }

        this.balance -= amount;
        transactions.add(new Transaction(date,amount,TransactionType.WITHDRAWAL,balance));
    }

    @Override
    public void printStatement(){
        System.out.println("Date || Amount || Balance");

        // Create a copy and reverse it for printing (most recent first)
        List<Transaction> reversedTransactions = new ArrayList<>(transactions);
        Collections.reverse(reversedTransactions);

        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (Transaction transaction : reversedTransactions) {
            String date = transaction.getDate().format(dateFormat);
            String amount = formatAmount(transaction.getAmount(), transaction.getType());

            System.out.println(date + " || " + amount + " || " + transaction.getBalance());
        }
    }

    private String formatAmount(int amount, TransactionType type) {
        if (type == TransactionType.DEPOSIT) {
            return String.valueOf(amount);
        } else {
            return "-" + amount;
        }
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public int getBalance() {
        return balance;
    }
}
