public class BankAccount {

    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Get balance
    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount!");
        }

        balance += amount;
        System.out.println("Deposit successful!");
    }

    // Withdraw method
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount!");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance!");
        }

        balance -= amount;
        System.out.println("Withdrawal successful!");
    }

    // Display account details
    public void displayAccountInfo() {
        System.out.println("\nAccount Holder: " + accountHolder);
        System.out.println("Current Balance: Rs." + balance);
    }
}