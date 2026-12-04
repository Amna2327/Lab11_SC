import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Task3 {

    static final List<Integer> sharedList = new CopyOnWriteArrayList<>();

    static class Writer implements Runnable {
        private final int startValue;

        Writer(int startValue) {
            this.startValue = startValue;
        }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                sharedList.add(startValue + i);
            }
        }
    }

    static class Reader implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                for (Integer value : sharedList) {
                    // Iterating over a snapshot, so this never throws
                    // ConcurrentModificationException even while writers add items.
                }
                System.out.println(Thread.currentThread().getName()
                        + " read list size: " + sharedList.size());
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread w1 = new Thread(new Writer(0), "Writer-1");
        Thread w2 = new Thread(new Writer(100), "Writer-2");
        Thread r1 = new Thread(new Reader(), "Reader-1");
        Thread r2 = new Thread(new Reader(), "Reader-2");

        w1.start();
        w2.start();
        r1.start();
        r2.start();

        w1.join();
        w2.join();
        r1.join();
        r2.join();

        System.out.println("Final list size: " + sharedList.size());
        System.out.println("Final list: " + sharedList);
    }
}