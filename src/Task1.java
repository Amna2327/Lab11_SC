public class Task1 {

    static class NumberPrinter implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Number: " + i);
            }
        }
    }

    static class SquarePrinter implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Square of " + i + " = " + (i * i));
            }
        }
    }

    public static void main(String[] args) {
        Thread numberThread = new Thread(new NumberPrinter());
        Thread squareThread = new Thread(new SquarePrinter());

        numberThread.start();
        squareThread.start();
    }
}