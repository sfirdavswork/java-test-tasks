public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 5, 6, 7, 8};
        int target = 11;

        int left = 0, right = arr.length - 1;
        boolean found = false;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                System.out.printf("%d + %d = %d%n", arr[left], arr[right], target);
                found = true;
                break;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        if (!found) {
            System.out.println("pair not found!");
        }
    }
}