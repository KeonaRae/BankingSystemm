
import java.util.Scanner;

class BankAccount {

    private String accountName;
    private double balance;

    public BankAccount(String accountName, double initialBalance) {
        this.accountName = accountName;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid deposit amount. Enter an amount greater than zero.");
            return;
        }

        balance += amount;

        System.out.println("Deposit successful!");
        System.out.println("New Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid withdrawal amount. Enter an amount greater than zero.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        balance -= amount;

        System.out.println("Withdrawal successful!");
        System.out.println("New Balance: " + balance);
    }

    public void display() {
        System.out.println("\n--- ACCOUNT INFORMATION ---");
        System.out.println("Account Name: " + accountName);
        System.out.println("Balance: " + balance);
    }
}

public class BankingSystemm {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount("John", 1000);

        int choice = 0;

        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Display Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    account.display();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    try {
                        double amount = Double.parseDouble(sc.nextLine().trim());
                        account.deposit(amount);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Please enter a numeric value.");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    try {
                        double amount = Double.parseDouble(sc.nextLine().trim());
                        account.withdraw(amount);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount. Please enter a numeric value.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the Banking System!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select from 1 to 4.");
            }

        } while (choice != 4);
        

        sc.close();
    }
}