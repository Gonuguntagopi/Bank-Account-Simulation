package task5;

 
import java.util.ArrayList;
import java.util.Scanner;

 
class Account {
 private String accountHolder;
 private double balance;
 private ArrayList<String> transactions;  

 // Constructor
 public Account(String accountHolder, double openingBalance) {
     this.accountHolder = accountHolder;
     this.balance = openingBalance;
     this.transactions = new ArrayList<>();
     transactions.add("Account created with balance: " + openingBalance);
 }

  
 public void deposit(double amount) {
     if (amount > 0) {
         balance += amount;
         transactions.add("Deposited: " + amount + " | Balance: " + balance);
         System.out.println("Deposited " + amount);
     } else {
         System.out.println("Deposit amount must be positive.");
     }
 }

 
 public void withdraw(double amount) {
     if (amount > 0 && amount <= balance) {
         balance -= amount;
         transactions.add("Withdrew: " + amount + " | Balance: " + balance);
         System.out.println(" Withdrew " + amount);
     } else if (amount > balance) {
         System.out.println("Not enough balance!");
     } else {
         System.out.println("Withdrawal amount must be positive.");
     }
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

 
public class BankApp {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

      
     System.out.print("Enter account holder name: ");
     String name = sc.nextLine();
     System.out.print("Enter opening balance: ");
     double openingBalance = sc.nextDouble();

     Account acc = new Account(name, openingBalance);

     
     boolean running = true;
     while (running) {
         System.out.println("\n===== Bank Menu =====");
         System.out.println("1. Deposit Money");
         System.out.println("2. Withdraw Money");
         System.out.println("3. Check Balance");
         System.out.println("4. View Transactions");
         System.out.println("5. Exit");
         System.out.print("Enter your choice: ");
         int choice = sc.nextInt();

         switch (choice) {
             case 1:
                 System.out.print("Enter deposit amount: ");
                 double depositAmt = sc.nextDouble();
                 acc.deposit(depositAmt);
                 break;
             case 2:
                 System.out.print("Enter withdrawal amount: ");
                 double withdrawAmt = sc.nextDouble();
                 acc.withdraw(withdrawAmt);
                 break;
             case 3:
                 acc.showBalance();
                 break;
             case 4:
                 acc.showTransactions();
                 break;
             case 5:
                 running = false;
                 System.out.println("Exiting... Goodbye!");
                 break;
             default:
                 System.out.println("Invalid choice. Try again!");
         }
     }

     sc.close();
 }
}
