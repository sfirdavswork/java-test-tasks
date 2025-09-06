import java.util.Arrays;

public class Main {
    public static int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int slow = 0;
        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow]) {
                slow++;
                nums[slow] = nums[fast];
            }
        }
        return slow + 1; // длина уникальной части
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3, 3, 3, 3};
        System.out.println("Original: " + Arrays.toString(nums));

        int len = removeDuplicates(nums);
        System.out.println("Unique length: " + len);
        System.out.println("Result: " + Arrays.toString(Arrays.copyOf(nums, len)));
    }
}
