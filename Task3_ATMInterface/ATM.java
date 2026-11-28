package Basic_java;

import java.util.Scanner;

// Class representing the user's bank account
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0.0;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount. Please enter a positive value.");
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrew: ₹" + amount);
            return true;
        } else if (amount > balance) {
            System.out.println("Transaction failed: Insufficient balance in your account.");
            return false;
        } else {
            System.out.println("Invalid withdrawal amount. Please enter a positive value.");
            return false;
        }
    }
}

// Class representing the ATM machine interface
class ATM {
    private BankAccount bankAccount;
    private Scanner scanner;

    public ATM(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice = 0;
        do {
            System.out.println("\n==========================================");
            System.out.println("            ATM INTERFACE MENU            ");
            System.out.println("==========================================");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Cash");
            System.out.println("3. Withdraw Cash");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number between 1 and 4.");
                scanner.next(); // Clear invalid input
                continue;
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    System.out.println("\nThank you for using the ATM. Have a great day!");
                    break;
                default:
                    System.out.println("Invalid choice! Please select a valid option from the menu.");
            }
        } while (choice != 4);
    }

    private void checkBalance() {
        System.out.println("\n--- Balance Inquiry ---");
        System.out.printf("Current Account Balance: ₹%.2f\n", bankAccount.getBalance());
    }

    private void depositMoney() {
        System.out.println("\n--- Deposit Cash ---");
        System.out.print("Enter amount to deposit: ₹");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            bankAccount.deposit(amount);
            checkBalance();
        } else {
            System.out.println("Invalid amount format. Please try again.");
            scanner.next();
        }
    }

    private void withdrawMoney() {
        System.out.println("\n--- Withdraw Cash ---");
        System.out.print("Enter amount to withdraw: ₹");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            bankAccount.withdraw(amount);
            checkBalance();
        } else {
            System.out.println("Invalid amount format. Please try again.");
            scanner.next();
        }
    }
}

// Main execution class
public class ATMInterface {
    public static void main(String[] args) {
        // Initialize user bank account with an initial balance of ₹10,000
        BankAccount userAccount = new BankAccount(10000.00);
        ATM atm = new ATM(userAccount);

        System.out.println("Welcome to the CodSoft ATM System!");
        atm.start();
    }
}