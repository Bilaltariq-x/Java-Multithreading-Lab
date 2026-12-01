package javaLab;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Condition;

class LockBuffer {
    private int item;
    private boolean available = false;

    private ReentrantLock lock = new ReentrantLock();
    private Condition condition = lock.newCondition();

    void produce(int value) throws InterruptedException {
        lock.lock();

        try {
            while (available) {
                condition.await();
            }

            item = value;
            available = true;

            System.out.println("Produced: " + item);
            condition.signal();
        } finally {
            lock.unlock();
        }
    }

    void consume() throws InterruptedException {
        lock.lock();

        try {
            while (!available) {
                condition.await();
            }

            System.out.println("Consumed: " + item);
            available = false;

            condition.signal();
        } finally {
            lock.unlock();
        }
    }
}

class LockProducer extends Thread {
    private LockBuffer buffer;

    LockProducer(LockBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                buffer.produce(i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Producer interrupted.");
        }
    }
}

class LockConsumer extends Thread {
    private LockBuffer buffer;

    LockConsumer(LockBuffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                buffer.consume();
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Consumer interrupted.");
        }
    }
}

public class LockProducerConsumerDemo {
    public static void main(String[] args) {
        LockBuffer buffer = new LockBuffer();

        LockProducer p = new LockProducer(buffer);
        LockConsumer c = new LockConsumer(buffer);

        p.start();
        c.start();
    }
}
