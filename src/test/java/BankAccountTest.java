import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import java.util.List;

public class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    public void setUp() {
        account = new BankAccount("A1001", "Sohil Khan", 1000.0);
    }

    @Test
    public void testInitialBalance() {
        assertEquals(1000.0, account.getBalance());
    }

    @Test
    public void testDepositValidAmount() {
        account.deposit(500);
        assertEquals(1500.0, account.getBalance());
    }

    @Test
    public void testDepositInvalidAmount() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-100));
    }

    @Test
    public void testWithdrawValidAmount() {
        account.withdraw(400);
        assertEquals(600.0, account.getBalance());
    }

    @Test
    public void testWithdrawInsufficientFunds() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> account.withdraw(2000));
        assertEquals("Insufficient balance", ex.getMessage());
    }

    @Test
    public void testTransactionHistoryRecorded() {
        account.deposit(200);
        account.withdraw(100);
        List<String> history = account.getTransactionHistory();

        assertTrue(history.get(1).contains("Deposited: ₹200"));
        assertTrue(history.get(2).contains("Withdrew: ₹100"));
    }
}
