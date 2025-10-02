public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountHolder, double initialBalance, double interestRate) {
        super(accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    // Overriding deposit method
    @Override
    public void deposit(double amount) {
        super.deposit(amount);
        applyInterest();
    }

    private void applyInterest() {
        double interest = balance * interestRate;
        balance += interest;
        transactionHistory.add("Interest added: " + interest);
        System.out.println("Interest added: " + interest);
    }
}
