import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankingSystemTest {

    private final PrintStream standardOut = System.out;
    private ByteArrayOutputStream outputStreamCaptor;

    @BeforeEach
    void setUp() {
        outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    void tearDown() {
        System.setOut(standardOut);
    }

    @Test
    void testConstructorNormalization() {
        assertAll(
            // TEST 1: Valid Name (with whitespace) and Valid Balance
            () -> {
                outputStreamCaptor.reset();
                BankingSystem acc = new BankingSystem("  Alice  ", 500.0);
                acc.display();
                String output = outputStreamCaptor.toString();
                assertTrue(output.contains("Account Name: Alice"), "Should trim account name");
                assertTrue(output.contains("Balance: 500.00"), "Should set initial balance to 500.00");
            },
            //TEST 2: Null/Blank Name and Negative Initial Balance
            () -> {
                outputStreamCaptor.reset();
                BankingSystem acc = new BankingSystem("   ", -250.0);
                acc.display();
                String output = outputStreamCaptor.toString();
                assertTrue(output.contains("Account Name: Unnamed Account"), "Should default blank name");
                assertTrue(output.contains("Balance: 0.00"), "Should default negative balance to 0.00");
            },
            // TEST 3: Null Name and NaN/Infinite Initial Balance
            () -> {
                outputStreamCaptor.reset();
                BankingSystem acc = new BankingSystem(null, Double.NaN);
                acc.display();
                String output = outputStreamCaptor.toString();
                assertTrue(output.contains("Account Name: Unnamed Account"), "Should default null name");
                assertTrue(output.contains("Balance: 0.00"), "Should default NaN balance to 0.00");
            }
        );
    }

    @Test
    void testDeposit() {
        BankingSystem acc = new BankingSystem("John", 1000.0);

        assertAll(
            // TEST 4: Valid deposit
            () -> {
                outputStreamCaptor.reset();
                acc.deposit(250.50);
                String output = outputStreamCaptor.toString();
                assertTrue(output.contains("Deposit Successful!"));
                assertTrue(output.contains("New balance: 1250.50"));
            },
            // TEST 5:  Zero deposit
            () -> {
                outputStreamCaptor.reset();
                acc.deposit(0.0);
                assertTrue(outputStreamCaptor.toString().contains("Invalid amount: Deposit must be a finite number greater than zero."));
            },
            // TEST 6: Negative deposit
            () -> {
                outputStreamCaptor.reset();
                acc.deposit(-50.0);
                assertTrue(outputStreamCaptor.toString().contains("Invalid amount: Deposit must be a finite number greater than zero."));
            },
            // TEST 7: Non-finite deposit (Infinity / NaN)
            () -> {
                outputStreamCaptor.reset();
                acc.deposit(Double.POSITIVE_INFINITY);
                assertTrue(outputStreamCaptor.toString().contains("Invalid amount: Deposit must be a finite number greater than zero."));
            }
        );
    }

    @Test
    void testWithdraw() {
        BankingSystem acc = new BankingSystem("John", 1000.0);

        assertAll(
            // TEST 8: Valid withdrawal
            () -> {
                outputStreamCaptor.reset();
                acc.withdraw(400.0);
                String output = outputStreamCaptor.toString();
                assertTrue(output.contains("Withdrawal Successful!"));
                assertTrue(output.contains("New balance: 600.00"));
            },
            // TEST 9: Insufficient funds
            () -> {
                outputStreamCaptor.reset();
                acc.withdraw(700.0);
                assertTrue(outputStreamCaptor.toString().contains("Insufficient Balance."));
            },
            // TEST 10: Exact remaining balance withdrawal
            () -> {
                outputStreamCaptor.reset();
                acc.withdraw(600.0);
                String output = outputStreamCaptor.toString();
                assertTrue(output.contains("Withdrawal Successful!"));
                assertTrue(output.contains("New balance: 0.00"));
            },
            // TEST 11: Negative withdrawal
            () -> {
                outputStreamCaptor.reset();
                acc.withdraw(-20.0);
                assertTrue(outputStreamCaptor.toString().contains("Invalid amount: Withdrawal must be a finite number greater than zero."));
            },
            // TEST 12: NaN withdrawal
            () -> {
                outputStreamCaptor.reset();
                acc.withdraw(Double.NaN);
                assertTrue(outputStreamCaptor.toString().contains("Invalid amount: Withdrawal must be a finite number greater than zero."));
            }
        );
    }
}