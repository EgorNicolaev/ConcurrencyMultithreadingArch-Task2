import java.util.List;

class SumNumbers implements Runnable {
    private final List<Integer> collection;
    private final Object lock;

    public SumNumbers(List<Integer> collection, Object lock) {
        this.collection = collection;
        this.lock = lock;
    }

    @Override
    public void run() {
        while (true) {
            int sum = 0;
            synchronized (lock) {
                for (int n : collection) {
                    sum += n;
                }
            }
            System.out.println("Sum: " + sum);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
