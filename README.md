# 🏦 Banking Service

A simple banking system that handles deposits, withdrawals, and transaction statements.

## ✨ Features

- ✅ Deposit money with date tracking
- ✅ Withdraw money with balance validation
- ✅ Print transaction history (newest first)
- ✅ Date formatting (dd/MM/yyyy)
- ✅ Amount formatting (negative for withdrawals)
- ✅ Comprehensive error handling
- ✅ Full unit test coverage (19 tests)

## 🏗️ Project Structure

```
src/
├── main/java/com/banking/
│   ├── Account.java           # Main account implementation
│   ├── AccountService.java    # Interface defining account operations
│   ├── Transaction.java       # Transaction record (immutable)
│   ├── TransactionType.java   # Enum: DEPOSIT, WITHDRAWAL
│   └── Main.java              # Demo application
└── test/java/com/banking/
    └── AccountTest.java       # Unit tests (19 tests)
```

## 🚀 How to Run

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Run the Application

```bash
mvn compile exec:java -Dexec.mainClass="com.banking.Main"
```

### Run Tests

```bash
mvn test
```

## 📋 Example Output

```
Date || Amount || Balance
10/01/2012 || -500 || 2500
10/01/2012 || 2000 || 3000
10/01/2012 || 1000 || 1000
```

## 🧪 Test Coverage

| Category              | Tests        |
| --------------------- | ------------ |
| Deposit operations    | 5 tests      |
| Withdrawal operations | 7 tests      |
| Transaction recording | 3 tests      |
| Initial state         | 2 tests      |
| Immutability          | 1 test       |
| Integration           | 1 test       |
| **Total**             | **19 tests** |

## 🛠️ Technical Decisions

1. **Interface-based design**: `AccountService` interface allows for different implementations
2. **Immutable transactions**: `Transaction` class uses `final` fields
3. **Modern Java Date API**: Uses `LocalDate` instead of deprecated `java.util.Date`
4. **Defensive copying**: `getTransactions()` returns an unmodifiable list
5. **Validation first**: All inputs are validated before processing
