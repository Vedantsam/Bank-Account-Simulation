import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bank account with basic operations
 */
public class Account {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private List<Transaction> transactionHistory;
    
    public Account(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        
        // Record initial deposit if balance > 0
        if (initialBalance > 0) {
            transactionHistory.add(new Transaction("INITIAL_DEPOSIT", initialBalance, balance));
        }
    }
    
    /**
     * Deposits money into the account
     * @param amount The amount to deposit
     * @return true if successful, false otherwise
     */
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Deposit amount must be positive.");
            return false;
        }
        
        balance += amount;
        transactionHistory.add(new Transaction("DEPOSIT", amount, balance));
        System.out.printf("Successfully deposited $%.2f. New balance: $%.2f%n", amount, balance);
        return true;
    }
    
    /**
     * Withdraws money from the account
     * @param amount The amount to withdraw
     * @return true if successful, false otherwise
     */
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
            return false;
        }
        
        if (amount > balance) {
            System.out.printf("Error: Insufficient funds. Available balance: $%.2f%n", balance);
            return false;
        }
        
        balance -= amount;
        transactionHistory.add(new Transaction("WITHDRAWAL", amount, balance));
        System.out.printf("Successfully withdrew $%.2f. New balance: $%.2f%n", amount, balance);
        return true;
    }
    
    /**
     * Gets the current account balance
     * @return Current balance
     */
    public double getBalance() {
        return balance;
    }
    
    /**
     * Gets the account number
     * @return Account number
     */
    public String getAccountNumber() {
        return accountNumber;
    }
    
    /**
     * Gets the account holder name
     * @return Account holder name
     */
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    /**
     * Displays the current account balance
     */
    public void displayBalance() {
        System.out.printf("Account: %s | Holder: %s | Balance: $%.2f%n", 
                         accountNumber, accountHolderName, balance);
    }
    
    /**
     * Displays the transaction history
     */
    public void displayTransactionHistory() {
        System.out.println("\n=== Transaction History ===");
        System.out.printf("Account: %s | Holder: %s%n", accountNumber, accountHolderName);
        System.out.println("----------------------------------------");
        
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (Transaction transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
        System.out.println("----------------------------------------");
    }
    
    /**
     * Gets a copy of the transaction history
     * @return List of transactions
     */
    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }
    
    @Override
    public String toString() {
        return String.format("Account[Number: %s, Holder: %s, Balance: $%.2f]", 
                           accountNumber, accountHolderName, balance);
    }
}
