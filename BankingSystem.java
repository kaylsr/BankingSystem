import java.util.InputMismatchException;
import java.util.Scanner;

public class BankingSystem {

    private final String accName;
    private double balance;

    public BankingSystem(String accName, double initialBalance){
        this.accName = accName;
        this.balance = Math.max(0.0, initialBalance);
    }

    public void deposit(double amount){
        if (amount <= 0){
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }
        balance += amount;
        System.out.println("Deposit Successful!");
        System.out.printf("New balance: %.2f%n", balance);
    }

    public void withdraw(double amount){
        if(amount <= 0){
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }
        if(amount <= balance){
            balance -= amount;
            System.out.println("Withdrawal Successful!");
            System.out.printf("New balance: %.2f%n", balance);
        } else{
            System.out.println("Insufficient Balance.");
        }
    }

    public void display(){
        System.out.println("Account Name: " + accName);
        System.out.printf("Balance: %.2f%n", balance);
    }

    private static int readInt(Scanner sc, String prompt){
        while(true){
            System.out.print(prompt);
            try {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid Input: Please enter a whole number.");
                sc.nextLine();
            }
        }
    }
    
    private static double readDouble(Scanner sc, String prompt){
        while(true){
            System.out.print(prompt);
            try {
                double value = sc.nextDouble();
                sc.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid Amount: Please enter a numeric value.");
                sc.nextLine();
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

            switch(choice){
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