package com.banking;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        // Desired behavior:
        Account account = new Account();
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        account.deposit(1000, LocalDate.parse("10-01-2012",dateFormat));
        account.deposit(2000, LocalDate.parse("10-01-2012",dateFormat));
        account.withdraw(500, LocalDate.parse("10-01-2012",dateFormat));

        account.printStatement();

        // ------------- Additional validation tests
        Account testAccount = new Account();

        try {
            testAccount.withdraw(100); // Insufficient funds
        } catch (Exception e) {
            System.out.println("Insufficient funds handled: " + e.getMessage());
        }

        try {
            testAccount.deposit(-50); // Invalid amount
        } catch (Exception e) {
            System.out.println("Invalid deposit handled: " + e.getMessage());
        }

    }
}