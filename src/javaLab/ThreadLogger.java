package javaLab;


import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

public class ThreadLogger {
    private static Logger logger = Logger.getLogger("ThreadLog");

    static {
        try {
            FileHandler handler = new FileHandler("thread_log.txt", true);
            handler.setFormatter(new SimpleFormatter());
            logger.addHandler(handler);
            logger.setUseParentHandlers(false);
        } catch (Exception e) {
            System.out.println("Logging error.");
        }
    }

    public static void main(String[] args) {
        logger.info("Main thread started.");

        Thread t1 = new Thread(() -> {
            logger.info("Thread 1 started.");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                logger.info("Thread 1 interrupted.");
            }

            logger.info("Thread 1 finished.");
        });

        Thread t2 = new Thread(() -> {
            logger.info("Thread 2 started.");
            logger.info("Thread 2 finished.");
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            logger.info("Main thread interrupted.");
        }

        logger.info("Main thread finished.");
    }
}
