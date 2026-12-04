import java.util.Random;

public class Task4 {

    static class BankAccount {
        private int balance;
        private int totalDeposited = 0;
        private int totalWithdrawn = 0;

        BankAccount(int initialBalance) {
            this.balance = initialBalance;
        }

        synchronized void deposit(int amount) {
            balance += amount;
            totalDeposited += amount;
        }

        synchronized boolean withdraw(int amount) {
            if (amount > balance) {
                return false; // insufficient funds, nothing changes
            }
            balance -= amount;
            totalWithdrawn += amount;
            return true;
        }

        synchronized int getBalance() {
            return balance;
        }

        synchronized int getTotalDeposited() {
            return totalDeposited;
        }

        synchronized int getTotalWithdrawn() {
            return totalWithdrawn;
        }
    }

    static class Client implements Runnable {
        private final BankAccount account;
        private final int operations;
        private final Random random = new Random();

        Client(BankAccount account, int operations) {
            this.account = account;
            this.operations = operations;
        }

        @Override
        public void run() {
            for (int i = 0; i < operations; i++) {
                int amount = random.nextInt(100) + 1; // 1 to 100
                if (random.nextBoolean()) {
                    account.deposit(amount);
                } else {
                    account.withdraw(amount);
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int initialBalance = 1000;
        int numClients = 5;
        int operationsPerClient = 1000;

        BankAccount account = new BankAccount(initialBalance);

        Thread[] clients = new Thread[numClients];
        for (int i = 0; i < numClients; i++) {
            clients[i] = new Thread(new Client(account, operationsPerClient), "Client-" + (i + 1));
            clients[i].start();
        }

        for (Thread t : clients) {
            t.join();
        }

        int expected = initialBalance + account.getTotalDeposited() - account.getTotalWithdrawn();

        System.out.println("Initial balance:   " + initialBalance);
        System.out.println("Total deposited:   " + account.getTotalDeposited());
        System.out.println("Total withdrawn:   " + account.getTotalWithdrawn());
        System.out.println("Final balance:     " + account.getBalance());
        System.out.println("Expected balance:  " + expected);
        System.out.println(account.getBalance() == expected
                ? "Check passed: balance is accurate."
                : "Check FAILED: balance is wrong.");
    }
}