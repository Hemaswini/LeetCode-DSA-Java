
import java.util.List;
import java.util.ArrayList;

public class FindAllNumbersDisappeared {

    public List<Integer> findDisappearedNumbers(int[] nums) {

        List<Integer> result = new ArrayList<>();

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int index = Math.abs(nums[i]) - 1;

            if (nums[index] > 0) {
                nums[index] = -nums[index];
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                result.add(i + 1);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        FindAllNumbersDisappeared obj = new FindAllNumbersDisappeared();

        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};

        System.out.println(obj.findDisappearedNumbers(nums));
    }
}
