public class StandardAccount implements IAccount {

    private int accountNumber;
    private double balance;
    private double creditLimit;

    public StandardAccount(int accountNumber, double creditLimit) {
        this.accountNumber = accountNumber;
        this.balance = 0;

        if (creditLimit > 0) {
            this.creditLimit = 0;
        } else {
            this.creditLimit = creditLimit;
        }
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
    }

    @Override
    public double withdraw(double amount) {
        double maxAllowed = balance - creditLimit;
        double withdrawn;

        if (amount <= maxAllowed) {
            withdrawn = amount;
        } else {
            withdrawn = maxAllowed;
        }

        balance -= withdrawn;
        return withdrawn;
    }

    @Override
    public double getCurrentBalance() {
        return balance;
    }

    @Override
    public int getAccountNumber() {
        return accountNumber;
    }
}
