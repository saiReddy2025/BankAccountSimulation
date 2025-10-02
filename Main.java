public class Main {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount("Alice", 1000.0, 0.05);

        account.deposit(500);
        account.withdraw(200);
        account.deposit(300);
        account.printTransactionHistory();
        System.out.println("Final Balance: " + account.getBalance());
    }
}
