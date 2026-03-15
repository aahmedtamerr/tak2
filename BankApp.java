class BankAccount {

    private String owner;
    private double balance;

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void transfer(BankAccount other, double amount) {
        if (balance >= amount) {
            balance -= amount;
            other.balance += amount;
            System.out.println("Transaction completed");
        } else {
            System.out.println("Transaction failed");
        }
    }
}

public class BankApp {

    public static void main(String[] args) {

        BankAccount mohamed = new BankAccount();
        mohamed.setOwner("Mohamed");
        mohamed.setBalance(1000);

        BankAccount ahmed = new BankAccount();
        ahmed.setOwner("Ahmed");
        ahmed.setBalance(500);

        mohamed.transfer(ahmed, 1500);
        mohamed.transfer(ahmed, 1200);

        System.out.println("Mohamed balance: " + mohamed.getBalance());
        System.out.println("Ahmed balance: " + ahmed.getBalance());
    }
}