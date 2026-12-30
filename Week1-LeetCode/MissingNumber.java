
public class MissingNumber {

    public int missingNumber(int[] nums) {

        int n = nums.length;
        int sum = n * (n + 1) / 2;

        for (int num : nums) {
            sum -= num;
        }

        return sum;
    }

    public static void main(String[] args) {

        MissingNumber obj = new MissingNumber();

        int[] nums = {3, 0, 1};

        System.out.println(obj.missingNumber(nums));
    }
}
