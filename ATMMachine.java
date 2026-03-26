import java.util.Scanner;

// Class for Bank Account
class BankAccount {
    private double balance;

    // Constructor
    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    // Check Balance
    public double getBalance() {
        return balance;
    }

    // Deposit Method
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited successfully.");
    }

    // Withdraw Method
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        } else {
            return false;
        }
    }
}

// ATM Class
class ATM {
    private BankAccount account;
    private Scanner sc = new Scanner(System.in);

    // Constructor
    public ATM(BankAccount account) {
        this.account = account;
    }

    // ATM Menu
    public void start() {
        int choice;

        do {
            System.out.println("\n----- ATM MENU -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;

                case 2:
                    deposit();
                    break;

                case 3:
                    withdraw();
                    break;

                case 4:
                    System.out.println("Thank you for using ATM.");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);
    }

    // Check Balance
    private void checkBalance() {
        System.out.println("Current Balance: " + account.getBalance());
    }

    // Deposit
    private void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        if (amount > 0) {
            account.deposit(amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    // Withdraw
    private void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount!");
        } 
        else if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful.");
        } 
        else {
            System.out.println("Insufficient balance.");
        }
    }
}

// Main Class
public class ATMMachine {
    public static void main(String[] args) {

        // Initial balance
        BankAccount userAccount = new BankAccount(1000);

        // Connect ATM with bank account
        ATM atm = new ATM(userAccount);

        // Start ATM
        atm.start();
    }
}