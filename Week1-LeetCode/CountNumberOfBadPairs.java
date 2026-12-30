
public class CountNumberOfBadPairs {

    public long countBadPairs(int[] nums) {

        int n = nums.length;
        long total = (long) n * (n - 1) / 2;
        long good = 0;

        java.util.HashMap<Integer, Integer> map = new java.util.HashMap<>();

        for (int i = 0; i < n; i++) {

            int key = nums[i] - i;

            if (map.containsKey(key)) {
                good += map.get(key);
            }

            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        return total - good;
    }

    public static void main(String[] args) {

        CountNumberOfBadPairs obj = new CountNumberOfBadPairs();

        int[] nums = {4, 1, 3, 3};

        System.out.println(obj.countBadPairs(nums));
    }
}
