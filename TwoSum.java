import java.util.Arrays;

public class TwoSum {
    // Input: nums = {2, 7, 11, 15}, target = 9
    // Output: {0, 1} because nums[0] + nums[1] = 9

    public static int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[0];
        }

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }

        return new int[0];
    }

    public static void main(String[] args) {
        int[] nums = { 4, 1, 7, 3 };
        int target = 7;

        int[] output = twoSum(nums, target);
        System.out.println(Arrays.toString(output));
    }
}
