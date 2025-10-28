# 🏦 Bank Account Simulation

A Java-based Object-Oriented Programming simulation of basic bank operations including deposits, withdrawals, and transaction history tracking.

## 📋 Features

- **Account Management**: Create and manage bank accounts with account numbers and holder names
- **Deposit Operations**: Add money to accounts with automatic transaction logging
- **Withdrawal Operations**: Remove money with balance validation and transaction logging
- **Transaction History**: Complete record of all account activities with timestamps
- **Balance Tracking**: Real-time balance updates and display
- **Input Validation**: Prevents invalid operations (negative amounts, insufficient funds)
- **Interactive Interface**: Menu-driven program for easy testing and demonstration

## 🏗️ Project Structure

```
Bank Account Simulation/
├── Account.java           # Main account class with core banking operations
├── Transaction.java       # Transaction data model with timestamp tracking
├── BankSimulation.java    # Main program with interactive menu system
└── README.md             # Project documentation
```

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Command line terminal or IDE

### Installation & Running

1. **Clone the repository**
   ```bash
   git clone <your-repository-url>
   cd "Bank Account Simulation"
   ```

2. **Compile the Java files**
   ```bash
   javac *.java
   ```

3. **Run the simulation**
   ```bash
   java BankSimulation
   ```

4. **Follow the interactive prompts** to create an account and perform banking operations

## 💻 Usage

### Creating an Account
When you run the program, you'll be prompted to:
- Enter account holder name
- Enter account number
- Set initial balance

### Available Operations
The program provides a menu with the following options:

1. **Deposit Money** - Add funds to your account
2. **Withdraw Money** - Remove funds (with balance validation)
3. **Check Balance** - View current account balance
4. **View Transaction History** - See all past transactions
5. **Exit** - Close the program

### Example Session
```
=== Welcome to Bank Account Simulation ===

Enter account holder name: Aniket Rathod
Enter account number: 123456789
Enter initial balance: $1000.00

Account created successfully!
Account: 123456789 | Holder: Aniket Rathod | Balance: $1000.00

=== Bank Account Menu ===
1. Deposit Money
2. Withdraw Money
3. Check Balance
4. View Transaction History
5. Exit
------------------------
```


## 🔧 Technical Details

- **Language**: Java
- **Paradigm**: Object-Oriented Programming
- **Key OOP Concepts Used**:
  - Encapsulation (private fields with public methods)
  - Data abstraction (Transaction class)
  - Input validation and error handling
  - Clean separation of concerns

## 📊 Sample Output

```
Successfully deposited $500.00. New balance: $1500.00

=== Transaction History ===
Account: 123456789 | Holder: Aniket Rathod
----------------------------------------
[2024-01-15 10:30:15] INITIAL_DEPOSIT: $1000.00 | Balance: $1000.00
[2024-01-15 10:32:22] DEPOSIT: $500.00 | Balance: $1500.00
[2024-01-15 10:33:45] WITHDRAWAL: $200.00 | Balance: $1300.00
----------------------------------------
```
👤 Author
Vedant

GitHub: @Vedantsam
Email: vedantvtst@gmail.com

## 🔮 Future Enhancements

- [ ] Multiple account types (Savings, Checking)
- [ ] Interest calculation
- [ ] Account transfer functionality


---

⭐ **Star this repository if you found it helpful!**
