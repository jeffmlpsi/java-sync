package sync;

import java.util.Random;

public class Synch01 {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }
    public synchronized void increment(int amt) {
        count += amt;
    }

    public synchronized int getCount() {
        return count;
    }
    
    public synchronized void decrement() {
        count--;
    }
    public synchronized void decrement(int amt) {
        count -= amt;
    }

    public void synchCodeBlock(String caller) {
        synchronized(this) {
            try {
                Random rand = new Random();
                int sleepVal = rand.nextInt(150,400);
                System.out.println("In synchCodeBlock called by " + caller + " sleeping for " + sleepVal + " ms");
                Thread.sleep(sleepVal);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
