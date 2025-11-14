public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("A1001", "Sohil Khan", 1000.0);
        System.out.println("Initial Balance: " + account.getBalance());
        account.deposit(200);
        account.withdraw(100);
        System.out.println("Transaction History:");
        for (String transaction : account.getTransactionHistory()) {
            System.out.println(transaction);
        }
    }
}
