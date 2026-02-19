import java.util.List;
import java.util.Random;

class RandomNumbers implements Runnable {
    private final List<Integer> collection;
    private final Object lock;
    private final Random random = new Random();

    public RandomNumbers(List<Integer> collection, Object lock) {
        this.collection = collection;
        this.lock = lock;
    }

    @Override
    public void run() {
        while (true) {
            int num = random.nextInt(500);
            synchronized (lock) {
                collection.add(num);
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
