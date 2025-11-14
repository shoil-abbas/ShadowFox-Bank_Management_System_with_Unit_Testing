import java.util.List;
import java.util.ArrayList;

public class BankAccount {
    
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private List<String> transactionHistory = new ArrayList<>();

    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        transactionHistory.add("Account created with initial balance: ₹" + initialBalance);
    }

    // Getters and Setters
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    //Deposit methods
    public void deposit(double amount) {
        if(amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive.");
        balance += amount;
        transactionHistory.add("Deposited: ₹" + amount + ", New Balance: ₹" + balance);
    }

    // Withdraw methods
    public void withdraw(double amount) {
        if(amount <= 0) throw new IllegalArgumentException("Withdraw amount must be positive.");
        if(amount > balance) throw new IllegalArgumentException("Insufficient balance");
        balance -= amount;
        transactionHistory.add("Withdrew: ₹" + amount + ", New Balance: ₹" + balance);
    }

    // Transaction history
    public List<String> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }
}