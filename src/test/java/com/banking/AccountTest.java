package com.banking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {
    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account();
    }

    // ==================== Deposit Tests ====================

    @Test
    @DisplayName("Should deposit money successfully")
    void shouldDepositMoney() {
        account.deposit(1000);
        assertEquals(1000, account.getBalance());
    }

    @Test
    @DisplayName("Should deposit money with specific date")
    void shouldDepositMoneyWithDate() {
        LocalDate date = LocalDate.of(2026, 1, 10);
        account.deposit(1000, date);
        
        assertEquals(1000, account.getBalance());
        assertEquals(1, account.getTransactions().size());
        assertEquals(date, account.getTransactions().get(0).getDate());
    }

    @Test
    @DisplayName("Should accumulate multiple deposits")
    void shouldAccumulateMultipleDeposits() {
        account.deposit(1000);
        account.deposit(2000);
        account.deposit(500);
        
        assertEquals(3500, account.getBalance());
        assertEquals(3, account.getTransactions().size());
    }

    @Test
    @DisplayName("Should throw exception for zero deposit")
    void shouldThrowForZeroDeposit() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> account.deposit(0)
        );
        assertEquals("Deposit amount must be positive", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception for negative deposit")
    void shouldThrowForNegativeDeposit() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> account.deposit(-100)
        );
        assertEquals("Deposit amount must be positive", exception.getMessage());
    }

    // ==================== Withdrawal Tests ====================

    @Test
    @DisplayName("Should withdraw money successfully")
    void shouldWithdrawMoney() {
        account.deposit(1000);
        account.withdraw(500);
        
        assertEquals(500, account.getBalance());
    }

    @Test
    @DisplayName("Should withdraw money with specific date")
    void shouldWithdrawMoneyWithDate() {
        account.deposit(1000);
        LocalDate date = LocalDate.of(2026, 1, 15);
        account.withdraw(500, date);
        
        assertEquals(500, account.getBalance());
        assertEquals(date, account.getTransactions().get(1).getDate());
    }

    @Test
    @DisplayName("Should withdraw entire balance")
    void shouldWithdrawEntireBalance() {
        account.deposit(1000);
        account.withdraw(1000);
        
        assertEquals(0, account.getBalance());
    }

    @Test
    @DisplayName("Should throw exception for insufficient funds")
    void shouldThrowForInsufficientFunds() {
        account.deposit(100);
        
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> account.withdraw(500)
        );
        assertTrue(exception.getMessage().contains("Insufficient funds"));
    }

    @Test
    @DisplayName("Should throw exception for withdrawal from empty account")
    void shouldThrowForWithdrawalFromEmptyAccount() {
        assertThrows(
            IllegalArgumentException.class,
            () -> account.withdraw(100)
        );
    }

    @Test
    @DisplayName("Should throw exception for zero withdrawal")
    void shouldThrowForZeroWithdrawal() {
        account.deposit(1000);
        
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> account.withdraw(0)
        );
        assertEquals("Withdrawal amount must be positive", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception for negative withdrawal")
    void shouldThrowForNegativeWithdrawal() {
        account.deposit(1000);
        
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> account.withdraw(-50)
        );
        assertEquals("Withdrawal amount must be positive", exception.getMessage());
    }

    // ==================== Transaction Recording Tests ====================

    @Test
    @DisplayName("Should record deposit transaction correctly")
    void shouldRecordDepositTransaction() {
        account.deposit(1000);
        
        Transaction transaction = account.getTransactions().get(0);
        assertEquals(1000, transaction.getAmount());
        assertEquals(TransactionType.DEPOSIT, transaction.getType());
        assertEquals(1000, transaction.getBalance());
    }

    @Test
    @DisplayName("Should record withdrawal transaction correctly")
    void shouldRecordWithdrawalTransaction() {
        account.deposit(1000);
        account.withdraw(400);
        
        Transaction transaction = account.getTransactions().get(1);
        assertEquals(400, transaction.getAmount());
        assertEquals(TransactionType.WITHDRAWAL, transaction.getType());
        assertEquals(600, transaction.getBalance());
    }

    @Test
    @DisplayName("Should track running balance in transactions")
    void shouldTrackRunningBalance() {
        account.deposit(1000);
        account.deposit(2000);
        account.withdraw(500);
        
        assertEquals(1000, account.getTransactions().get(0).getBalance());
        assertEquals(3000, account.getTransactions().get(1).getBalance());
        assertEquals(2500, account.getTransactions().get(2).getBalance());
    }

    // ==================== Initial State Tests ====================

    @Test
    @DisplayName("Should start with zero balance")
    void shouldStartWithZeroBalance() {
        assertEquals(0, account.getBalance());
    }

    @Test
    @DisplayName("Should start with empty transactions")
    void shouldStartWithEmptyTransactions() {
        assertTrue(account.getTransactions().isEmpty());
    }

    // ==================== Immutability Tests ====================

    @Test
    @DisplayName("Should return immutable transaction list")
    void shouldReturnImmutableTransactionList() {
        account.deposit(1000);
        
        assertThrows(
            UnsupportedOperationException.class,
            () -> account.getTransactions().add(null)
        );
    }

    // ==================== Integration Tests ====================

    @Test
    @DisplayName("Should handle complex transaction sequence")
    void shouldHandleComplexTransactionSequence() {
        // Simulating the example from the requirements
        LocalDate date = LocalDate.of(2012, 1, 10);
        
        account.deposit(1000, date);
        account.deposit(2000, date);
        account.withdraw(500, date);
        
        assertEquals(2500, account.getBalance());
        assertEquals(3, account.getTransactions().size());
        
        // Verify final transaction
        Transaction lastTransaction = account.getTransactions().get(2);
        assertEquals(500, lastTransaction.getAmount());
        assertEquals(TransactionType.WITHDRAWAL, lastTransaction.getType());
        assertEquals(2500, lastTransaction.getBalance());
    }
}
