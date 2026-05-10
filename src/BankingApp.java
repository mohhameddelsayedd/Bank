import java.util.ArrayList;
import java.util.Scanner;

// =========================
// Base Class
// =========================
class BankAccount {

    protected int accountNumber;
    protected double balance;
    protected ArrayList<String> transactions;

    public BankAccount(int accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0;
        this.transactions = new ArrayList<>();
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount!");
        }
        balance += amount;
        transactions.add("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount!");
        }
        if (amount > balance) {
            throw new ArithmeticException("Insufficient balance!");
        }
        balance -= amount;
        transactions.add("Withdrawn: " + amount);
    }

    public void showBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public void showTransactions() {
        System.out.println("\n--- Transaction History ---");
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}

// =========================
// Derived Class
// =========================
class SavingsAccount extends BankAccount {

    public SavingsAccount(int accountNumber) {
        super(accountNumber);
    }

    public void addInterest(double rate) {
        double interest = balance * rate;
        balance += interest;
        transactions.add("Interest added: " + interest);
    }
}

// =========================
// Main Class (لازم تكون public)
// =========================
public class BankingApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter account number: ");
        int accNum = input.nextInt();

        SavingsAccount account = new SavingsAccount(accNum);

        int choice;

        do {
            System.out.println("\n===== Banking Menu =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Show Transactions");
            System.out.println("5. Add Interest");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            choice = input.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter amount: ");
                        double dep = input.nextDouble();
                        account.deposit(dep);
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        double wit = input.nextDouble();
                        account.withdraw(wit);
                        break;

                    case 3:
                        account.showBalance();
                        break;

                    case 4:
                        account.showTransactions();
                        break;

                    case 5:
                        System.out.print("Enter interest rate (e.g. 0.05): ");
                        double rate = input.nextDouble();
                        account.addInterest(rate);
                        break;

                    case 6:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 6);

        input.close();
    }
}