package sync;

public class NoSync {
    private int count = 0;

    public void increment() {
        count++;
    }


     public void increment(int amt) {
        count += amt;
    }

    public int getCount() {
        return count;
    }
    
    public  void decrement() {
        count--;
    }

    public  void decrement(int amt) {
        count -= amt;
    }

}
