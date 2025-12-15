class BankAccount {
    private int balance = 1000;

    synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() +
                " deposited " + amount + ", Balance: " + balance);
    }

    synchronized void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() +
                    " withdrew " + amount + ", Balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() +
                    " tried to withdraw " + amount + " (Insufficient balance)");
        }
    }

    int getBalance() {
        return balance;
    }
}

class Client extends Thread {
    BankAccount account;

    Client(BankAccount account) {
        this.account = account;
    }

    public void run() {
        account.deposit(500);
        account.withdraw(300);
    }
}

public class Task4 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread c1 = new Client(account);
        Thread c2 = new Client(account);
        Thread c3 = new Client(account);

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("Final Account Balance: " + account.getBalance());
    }
}
