public class Task2 {

    static int counter = 0;

    static synchronized void increment() {
        counter++;
    }

    static class Incrementer implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 100; i++) {
                increment();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new Incrementer());
        Thread t2 = new Thread(new Incrementer());
        Thread t3 = new Thread(new Incrementer());

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final counter value: " + counter);
    }
}