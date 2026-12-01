import java.util.InputMismatchException;
import java.util.Scanner;

public class BankingSystem {

    private static final String DEFAULT_ACCOUNT_NAME = "Unnamed Account";

    private final String accName;
    private double balance;

    public BankingSystem(String accName, double initialBalance) {
        this.accName = normalizeAccountName(accName);
        this.balance = normalizeInitialBalance(initialBalance);
    }

    private static String normalizeAccountName(String name) {
        if (name == null || name.isBlank()) {
            return DEFAULT_ACCOUNT_NAME;
        }
        return name.trim();
    }

    private static double normalizeInitialBalance(double initialBalance) {
        if (!Double.isFinite(initialBalance) || initialBalance < 0.0) {
            return 0.0;
        }
        return initialBalance;
    }

    private static boolean isValidTransactionAmount(double amount) {
        return Double.isFinite(amount) && amount > 0.0;
    }

    public void deposit(double amount) {
        if (!isValidTransactionAmount(amount)) {
            System.out.println("Invalid amount: Deposit must be a finite number greater than zero.");
            return;
        }

        balance += amount;
        System.out.println("Deposit Successful!");
        System.out.printf("New balance: %.2f%n", balance);
    }

    public void withdraw(double amount) {
        if (!isValidTransactionAmount(amount)) {
            System.out.println("Invalid amount: Withdrawal must be a finite number greater than zero.");
            return;
        }

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful!");
            System.out.printf("New balance: %.2f%n", balance);
        } else {
            System.out.println("Insufficient Balance.");
        }
    }

    public void display() {
        System.out.println("Account Name: " + accName);
        System.out.printf("Balance: %.2f%n", balance);
    }

    private static void clearLine(Scanner sc) {
        if (sc.hasNextLine()) {
            sc.nextLine();
        }
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = sc.nextInt();
                clearLine(sc);
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid Input: Please enter a whole number.");
                clearLine(sc);
            }
        }
    }

    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = sc.nextDouble();
                clearLine(sc);
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid Amount: Please enter a numeric value.");
                clearLine(sc);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankingSystem account = new BankingSystem("John", 1000.0);

        int choice;
        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Display Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            choice = readInt(sc, "Enter Choice: ");

            switch (choice) {
                case 1 -> account.display();
                case 2 -> {
                    double amount = readDouble(sc, "Enter Amount: ");
                    account.deposit(amount);
                }
                case 3 -> {
                    double amount = readDouble(sc, "Enter Amount: ");
                    account.withdraw(amount);
                }
                case 4 -> System.out.println("Thank you for banking!");
                default -> System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}