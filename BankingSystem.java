import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class Account {
    private int accountNumber;
    private String accountHolderName;
    private double balance;
    private String email;
    private String phoneNumber;

    public Account(int accountNumber, String accountHolderName, double balance, String email, String phoneNumber) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. New Balance: " + String.format("%.2f", balance));
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawal successful. New Balance: " + String.format("%.2f", balance));
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void displayAccountDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + String.format("%.2f", balance));
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("-----------------------");
    }

    public void updateContactDetails(String email, String phoneNumber) {
        this.email = email;
        this.phoneNumber = phoneNumber;
        System.out.println("Contact details updated successfully.");
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}

public class BankingSystem {
    private ArrayList<Account> accounts = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private int nextAccountNumber = 1001;

    public static void main(String[] args) {
        new BankingSystem().mainMenu();
    }

    public void mainMenu() {
        System.out.println("Welcome to the Banking Application!");
        while (true) {
            System.out.println("\n1. Create Account\n2. Deposit\n3. Withdraw\n4. View Details\n5. Update Contact\n6. Exit");
            int choice = getIntInput("Enter your choice: ");
            Account acc;

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    acc = findAccount();
                    if (acc != null) {
                        acc.deposit(getDoubleInput("Enter amount to deposit: "));
                    }
                    break;
                case 3:
                    acc = findAccount();
                    if (acc != null) {
                        acc.withdraw(getDoubleInput("Enter amount to withdraw: "));
                    }
                    break;
                case 4:
                    acc = findAccount();
                    if (acc != null) {
                        acc.displayAccountDetails();
                    }
                    break;
                case 5:
                    acc = findAccount();
                    if (acc != null) {
                        System.out.print("Enter new email: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter new phone number: ");
                        String phone = scanner.nextLine();
                        acc.updateContactDetails(email, phone);
                    }
                    break;
                case 6:
                    System.out.println("Exiting... Thank you for using the Banking Application!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private void createAccount() {
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();
        double balance = getDoubleInput("Enter initial deposit amount: ");
        System.out.print("Enter email address: ");
        String email = scanner.nextLine();
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();
        accounts.add(new Account(nextAccountNumber, name, balance, email, phone));
        System.out.println("Account created successfully with Account Number: " + nextAccountNumber++);
    }

    private Account findAccount() {
        int accNo = getIntInput("Enter account number: ");
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        System.out.println("Account not found!");
        return null;
    }

    private int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }


    private double getDoubleInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = scanner.nextDouble();
                scanner.nextLine(); // Consume newline
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid amount.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }
}


