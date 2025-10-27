import java.util.Scanner;

/**
 * Main class to demonstrate bank account operations
 */
public class BankSimulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Welcome to Bank Account Simulation ===");
        System.out.println();
        
        // Create a new account
        System.out.print("Enter account holder name: ");
        String holderName = scanner.nextLine();
        
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        System.out.print("Enter initial balance: $");
        double initialBalance = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        Account account = new Account(accountNumber, holderName, initialBalance);
        
        System.out.println("\nAccount created successfully!");
        account.displayBalance();
        
        // Menu-driven interface
        boolean running = true;
        while (running) {
            displayMenu();
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: $");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    break;
                    
                case 2:
                    System.out.print("Enter withdrawal amount: $");
                    double withdrawalAmount = scanner.nextDouble();
                    account.withdraw(withdrawalAmount);
                    break;
                    
                case 3:
                    account.displayBalance();
                    break;
                    
                case 4:
                    account.displayTransactionHistory();
                    break;
                    
                case 5:
                    System.out.println("Thank you for using Bank Simulation!");
                    running = false;
                    break;
                    
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n=== Bank Account Menu ===");
        System.out.println("1. Deposit Money");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Check Balance");
        System.out.println("4. View Transaction History");
        System.out.println("5. Exit");
        System.out.println("------------------------");
    }
}
