package JAVA.Banking_System;

import java.util.*; // Import Scanner for user input

// -------------------- Custom Exception Classes --------------------

// Exception for invalid deposits (like depositing 0 or negative amount)
class InvalidDepositException extends Exception {
    public InvalidDepositException(String msg) {
        super(msg); // Pass message to parent Exception class
    }
}

// Exception for insufficient balance during withdrawal
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) {
        super(msg);
    }
}

// Exception for withdrawal limit exceeded
class LimitExceededException extends Exception {
    public LimitExceededException(String msg) {
        super(msg);
    }
}

// -------------------- Bank Class --------------------
class Bank {
    private int balance; // Current balance in the account

    // Constructor → initializes account with given amount
    public Bank(int amount) {
        balance = amount;
    }

    // Deposit method → adds money to balance
    public void Deposit(int amount) throws InvalidDepositException {
        // If deposit amount is invalid (0 or less), throw exception
        if (amount <= 0) {
            throw new InvalidDepositException("Deposit must be positive.");
        } else {
            balance += amount; // Add to balance
            System.out.println("Deposited....");
            System.out.println("Bank Balance : " + balance);
        }
    }

    // Withdraw method → withdraw money from balance
    public void Withdraw(int amount) throws LimitExceededException, InsufficientBalanceException {
        // If amount is more than withdrawal limit (₹25000)
        if (amount >= 25000) {
            throw new LimitExceededException("Withdrawal limit exceeded! Max: ₹25000");
        }
        // If amount is more than available balance
        else if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance!");
        }
        // Valid withdrawal
        else {
            balance -= amount;
            System.out.println("Bank Balance : " + balance);
        }
    }

    // Show current balance
    public void CheckBalance() {
        System.out.println("Bank Balance : " + balance);
    }
}

// -------------------- Main Class --------------------
public class Main {
    public static void main(String args[]) {
        // Create an account with ₹1000 initial balance
        Bank acc1 = new Bank(1000);

        Scanner sc = new Scanner(System.in); // For user input

        // Show Menu
        System.out.println("Welcome to ABC Bank");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");

        // Infinite loop for repeated banking operations
        while (true) {
            System.out.println("Enter choice:");
            int choice = sc.nextInt(); // Read user choice

            try {
                if (choice == 1) {
                    // Deposit money
                    System.out.println("Enter amount:");
                    int amount = sc.nextInt();
                    acc1.Deposit(amount); // May throw InvalidDepositException
                } else if (choice == 2) {
                    // Withdraw money
                    System.out.println("Enter amount:");
                    int amount = sc.nextInt();
                    acc1.Withdraw(amount); // May throw LimitExceededException or InsufficientBalanceException
                } else if (choice == 3) {
                    // Check balance
                    acc1.CheckBalance();
                } else if (choice == 4) {
                    // Exit program
                    System.out.println("Thank you for using ABC Bank");
                    break; // Break the loop
                } else {
                    // Invalid option
                    System.out.println("Invalid Choice");
                }
            }
            // Catch any exceptions thrown during deposit/withdraw
            catch (Exception e) {
                System.out.println(e.getMessage()); // Print custom error message
            }
        }

        sc.close(); // Close scanner (good practice)
    }
}
