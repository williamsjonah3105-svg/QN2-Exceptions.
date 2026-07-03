// File: BankAccount.java
public class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    // The method that declares and throws our custom checked exception
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient balance! Requested: " 
                                                   + amount + ", Available: " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal successful. New balance: " + balance);
    }

    // MAIN METHOD 
    public static void main(String[] args) {
        BankAccount account = new BankAccount(500.0);
        
        try {
            System.out.println("Attempting to withdraw 200...");
            account.withdraw(200); // Should succeed
            System.out.println("Attempting to withdraw 400...");
            account.withdraw(400); // Should throw the custom exception
        } catch (InsufficientFundsException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}