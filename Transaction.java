import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single bank transaction
 */
public class Transaction {
    private String type; // "DEPOSIT" or "WITHDRAWAL"
    private double amount;
    private LocalDateTime timestamp;
    private double balanceAfterTransaction;
    
    public Transaction(String type, double amount, double balanceAfterTransaction) {
        this.type = type;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getters
    public String getType() {
        return type;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public double getBalanceAfterTransaction() {
        return balanceAfterTransaction;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("[%s] %s: $%.2f | Balance: $%.2f", 
                           timestamp.format(formatter), type, amount, balanceAfterTransaction);
    }
}
