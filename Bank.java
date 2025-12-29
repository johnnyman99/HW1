import java.util.ArrayList;
import java.util.List;

public class Bank implements IBank {
    private final List<IAccount> accounts;

    public Bank() {
        this.accounts = new ArrayList<>();
    }

    @Override
    public void openAccount(IAccount account) {
        if (account != null) {
            accounts.add(account);
        }
    }

    @Override
    public void closeAccount(int accountNumber) {
        IAccount found = null;

        for (IAccount acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                found = acc;
                break;
            }
        }

        if (found == null) return;

        // Spec says "positive" — I'd interpret "no debt" as >= 0 to be practical.
        if (found.getCurrentBalance() > 0) {
            accounts.remove(found);
        } else {
            System.out.println("Cannot close account with debt.");
        }
        
    }

    @Override
    public List<IAccount> getAllAccounts() {
        return new ArrayList<>(accounts); // return a copy so callers can't mutate your list
    }

    @Override
    public List<IAccount> getAllAccountsInDebt() {
        List<IAccount> result = new ArrayList<>();
        for (IAccount acc : accounts) {
            if (acc.getCurrentBalance() < 0) {
                result.add(acc);
            }
        }
        return result;
    }

    @Override
    public List<IAccount> getAllAccountsWithBalance(double minBalance) {
        List<IAccount> result = new ArrayList<>();
        for (IAccount acc : accounts) {
            if (acc.getCurrentBalance() > minBalance) {
                result.add(acc);
            }
        }
        return result;
    }
}
