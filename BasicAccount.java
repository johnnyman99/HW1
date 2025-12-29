public class BasicAccount implements IAccount {

    private int accountNumber;
    private double balance;
    private double withdrawalLimit;

    public BasicAccount(int accountNumber, double withdrawalLimit) {
        this.accountNumber = accountNumber;
        this.balance = 0;

        // Spec says "withdrawal Limit as a positive double".
        // If someone sends negative, safest is to treat it as 0.
        if (withdrawalLimit < 0) {
            this.withdrawalLimit = 0;
        } else {
            this.withdrawalLimit = withdrawalLimit;
        }
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
    }

    @Override
    public double withdraw(double amount) {
        // Basic account creditLimit = 0, so you cannot go below 0.
        // Also cannot withdraw more than withdrawalLimit.
        double maxByBalance = balance; // can't exceed balance
        double maxAllowed = Math.min(maxByBalance, withdrawalLimit);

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
