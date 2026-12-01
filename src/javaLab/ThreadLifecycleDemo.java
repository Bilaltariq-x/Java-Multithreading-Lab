package javaLab;

class CalculationThread extends Thread {
    private volatile boolean running = true;

    public void run() {
        int i = 1;

        while (running && i <= 5) {
            System.out.println("Calculation: " + (i * i));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }

            i++;
        }

        System.out.println("Calculation thread stopped oh noo.");
    }

    public void stopThread() {
        running = false;
        interrupt();
    }
}

class LoggingThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Logging data: " + i);

            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                break;
            }
        }

        System.out.println("Logging thread finished.");
    }
}

public class ThreadLifecycleDemo {
    public static void main(String[] args) throws InterruptedException {
        CalculationThread t1 = new CalculationThread();
        LoggingThread t2 = new LoggingThread();

        t1.start();
        t2.start();

        t2.join();

        t1.stopThread();

        System.out.println("Main thread finished.");
    }
}
