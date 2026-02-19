import java.util.List;

class SqrtSumSquaresNumbers implements Runnable {
    private final List<Integer> collection;
    private final Object lock;

    public SqrtSumSquaresNumbers(List<Integer> collection, Object lock) {
        this.collection = collection;
        this.lock = lock;
    }

    @Override
    public void run() {
        while (true) {
            int sumSquares = 0;
            synchronized (lock) {
                for (int n : collection) {
                    sumSquares += n * n;
                }
            }
            double sqrt = Math.sqrt(sumSquares);
            System.out.println("Sqrt of sum of squares: " + sqrt);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}