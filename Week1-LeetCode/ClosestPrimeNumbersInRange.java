
public class ClosestPrimeNumbersInRange {

    public int[] closestPrimes(int left, int right) {

        int[] result = {-1, -1};

        int first = -1;
        int second = -1;
        int minDifference = Integer.MAX_VALUE;

        for (int num = left; num <= right; num++) {

            if (isPrime(num)) {

                if (first == -1) {
                    first = num;
                } else {
                    second = num;

                    int difference = second - first;

                    if (difference < minDifference) {
                        minDifference = difference;
                        result[0] = first;
                        result[1] = second;
                    }

                    first = second;
                }
            }
        }

        return result;
    }

    public boolean isPrime(int num) {

        if (num < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        ClosestPrimeNumbersInRange obj = new ClosestPrimeNumbersInRange();

        int left = 10;
        int right = 19;

        int[] result = obj.closestPrimes(left, right);

        System.out.println(java.util.Arrays.toString(result));
    }
}
