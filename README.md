# Bank Account Management System with Unit Testing

A simple Java-based bank account management system that demonstrates object-oriented programming principles and unit testing with JUnit 5. The system allows users to create bank accounts, perform deposits and withdrawals, and view transaction history with Indian Rupee (₹) currency formatting.

## Features

- **Account Creation**: Create a new bank account with account number, holder name, and initial balance.
- **Deposit**: Add money to the account with validation for positive amounts.
- **Withdrawal**: Withdraw money with checks for sufficient balance and positive amounts.
- **Transaction History**: Maintain a record of all transactions including account creation, deposits, and withdrawals.
- **Currency Formatting**: All monetary values are displayed with the Indian Rupee symbol (₹).
- **Unit Testing**: Comprehensive test suite covering all functionality with JUnit 5.

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher

## Installation and Setup

1. Clone or download the project to your local machine.

2. Navigate to the project directory:
   ```
   cd "Bank Account Management System with Unit Testing"
   ```

3. Compile the project:
   ```
   mvn compile
   ```

4. Test the project:
   ```
   mvn test
   ```

5. Run the main application (optional, for demonstration):
   ```
   java -cp target/classes Main
   ```

## Usage

The `BankAccount` class provides the core functionality:

```java
// Create a new account
BankAccount account = new BankAccount("A1001", "John Doe", 1000.0);

// Deposit money
account.deposit(500.0);

// Withdraw money
account.withdraw(200.0);

// View transaction history
List<String> history = account.getTransactionHistory();
for (String transaction : history) {
    System.out.println(transaction);
}
```

## Testing

Run the unit tests using Maven:

```
mvn test
```

The test suite includes:
- Initial balance verification
- Deposit functionality (valid and invalid amounts)
- Withdrawal functionality (valid amounts, insufficient funds, invalid amounts)
- Transaction history recording

All tests should pass successfully.

## Project Structure

```
src/
├── main/java/
│   ├── BankAccount.java    # Main bank account class
│   └── Main.java           # Demonstration class
└── test/java/
    └── BankAccountTest.java # Unit test class
pom.xml                     # Maven configuration
README.md                   # This file
```

## Dependencies

- JUnit 5 (for testing)
- Maven Surefire Plugin (for running tests)

## Contributing

Feel free to fork the project and submit pull requests for improvements or additional features.

## License

This project is open-source and available under the MIT License.
