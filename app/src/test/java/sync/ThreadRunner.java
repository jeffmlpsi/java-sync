package sync;
import java.util.Random;

public class ThreadRunner {
    public static void runNoSync() {
        NoSync noSync = new NoSync();

        Thread incrementer = new Thread(() -> {
            Random rand = new Random();
            for (int i = 0; i < 1000; i++) {
                noSync.increment();
                int amt = rand.nextInt(40,97);
                noSync.increment(amt);
            }
        });

        Thread decrementer = new Thread(() -> {
         Random rand = new Random();
            for (int i = 0; i < 1000; i++) {
                noSync.decrement();
                int amt = rand.nextInt(1,5);
                noSync.decrement(amt);
            }
        });

        incrementer.start();
        decrementer.start();

        try {
            incrementer.join();
            decrementer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final count (NoSync): " + noSync.getCount());
    }

    public static void runSync() {
        Synch01 noSync = new Synch01();

        Thread incrementer = new Thread(() -> {
            Random rand = new Random();
            for (int i = 0; i < 1000; i++) {
                noSync.increment();
                int amt = rand.nextInt(5,47);
                noSync.increment(amt);
            }
        });

        Thread decrementer = new Thread(() -> {
         Random rand = new Random();
            for (int i = 0; i < 1000; i++) {
                noSync.decrement();
                int amt = rand.nextInt(1,5);
                noSync.decrement(amt);
            }
        });

        incrementer.start();
        decrementer.start();

        try {
            incrementer.join();
            decrementer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final count (Sync): " + noSync.getCount());
    }

    public static void runSynchCodeBlock() {
        Synch01 synch01 = new Synch01();
        Runnable task1= () -> {
            for (int i = 0; i < 10; i++) {
                synch01.synchCodeBlock("Task1");
            }
        };
        Runnable task2= () -> {
            for (int i = 0; i < 10; i++) {
                synch01.synchCodeBlock("Task2");
            }
        };
        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();    
        }
    
    }

}
