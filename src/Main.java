void main() {
    List<Integer> collection = new ArrayList<>();
    var lock = new Object();

    var randomNumbers = new Thread(new RandomNumbers(collection, lock));
    var sumNumbers = new Thread(new SumNumbers(collection, lock));
    var sqrtSumSquaresNumbers = new Thread(new SqrtSumSquaresNumbers(collection, lock));

    randomNumbers.start();
    sumNumbers.start();
    sqrtSumSquaresNumbers.start();
}

