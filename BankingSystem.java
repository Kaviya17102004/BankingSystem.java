import java.util.ArrayList;
import java.util.Scanner;
class Account {
    private int accountNumber;
    private String name;
    private String accountType;
    private double balance;
    public Account(int accountNumber, String name, String accountType, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.accountType = accountType;
        this.balance = balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully");
        } else {
            System.out.println("Invalid amount");
        }
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn successfully");
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }
    public void checkBalance() {
        System.out.println("Current balance: " + balance);
    }
    public void showAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
        System.out.println("---------------------------");
    }
    public int getAccountNumber() {
        return accountNumber;
    }
}
class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void createAccount(int accountNumber, String name, String accountType, double balance) {
        Account acc = new Account(accountNumber, name, accountType, balance);
        accounts.add(acc);
        System.out.println("Account created successfully");
    }
    public Account findAccount(int accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }
    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available");
        } else {
            for (Account acc : accounts) {
                acc.showAccountDetails();
            }
        }
    }
}
public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        int choice;
        do {
            System.out.println("==== Banking System ====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Show All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    int accNum;
                    do {
                        System.out.print("Enter 6-digit Account Number: ");
                        accNum = sc.nextInt();
                        if (accNum < 100000 || accNum > 999999) {
                            System.out.println("Invalid! Account number must be 6 digits");
                        }
                    } while (accNum < 100000 || accNum > 999999);

                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Account Type (Savings/Current): ");
                    String type = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();
                    bank.createAccount(accNum, name, type, balance);
                    break;
                case 2:
                    System.out.print("Enter Account Number: ");
                    int depAcc = sc.nextInt();
                    Account depositAccount = bank.findAccount(depAcc);
                    if (depositAccount != null) {
                        System.out.print("Enter amount to deposit: ");
                        double depAmount = sc.nextDouble();
                        depositAccount.deposit(depAmount);
                    } else {
                        System.out.println("Account not found");
                    }
                    break;
                case 3:
                    System.out.print("Enter Account Number: ");
                    int withAcc = sc.nextInt();
                    Account withdrawAccount = bank.findAccount(withAcc);
                    if (withdrawAccount != null) {
                        System.out.print("Enter amount to withdraw: ");
                        double withAmount = sc.nextDouble();
                        withdrawAccount.withdraw(withAmount);
                    } else {
                        System.out.println("Account not found");
                    }
                    break;
                case 4:
                    System.out.print("Enter Account Number: ");
                    int balAcc = sc.nextInt();
                    Account balanceAccount = bank.findAccount(balAcc);
                    if (balanceAccount != null) {
                        balanceAccount.checkBalance();
                    } else {
                        System.out.println("Account not found");
                    }
                    break;
                case 5:
                    bank.showAllAccounts();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again");
            }
            System.out.println();
        } while (choice != 6);
        sc.close();
    }
}
