public class Main {
    public static void main(String[] args) {

        IAccount a1 = new StandardAccount(1001, 500);
        IAccount a2 = new BasicAccount(2002, 100);
        IAccount a3 = new PremiumAccount(3003);

        a1.deposit(200);
        System.out.println("Standard balance: " + a1.getCurrentBalance());
        System.out.println("Standard withdrew: " + a1.withdraw(600));
        System.out.println("Standard balance after: " + a1.getCurrentBalance());

        a2.deposit(200);
        System.out.println("Basic withdrew: " + a2.withdraw(150));
        System.out.println("Basic balance after: " + a2.getCurrentBalance());

        a3.deposit(50);
        System.out.println("Premium withdrew: " + a3.withdraw(500));
        System.out.println("Premium balance after: " + a3.getCurrentBalance());
    }
}
