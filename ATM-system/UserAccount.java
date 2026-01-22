public class UserAccount {
    private int pin = 1234;
    private double balance = 10000;

    public boolean validatePin(int enteredPin) {
        return pin == enteredPin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit successful.");
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Please collect your cash.");
            return true;
        } else {
            System.out.println("Insufficient balance.");
            return false;
        }
    }
}
