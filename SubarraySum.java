public class SubarraySum {
    public static int[] findSubarray(int[] arr, int target) {
        int start = 0;
        int sum = 0;

        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];

            // Shrink the window if sum exceeds target
            while (sum > target && start < end) {
                sum -= arr[start];
                start++;
            }

            // Check if we found the target sum
            if (sum == target) {
                // Return 1-based indices
                return new int[]{start + 1, end + 1};
            }
        }

        // No subarray found
        return new int[]{-1};
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 7, 5};
        int target1 = 12;
        System.out.println(java.util.Arrays.toString(findSubarray(arr1, target1))); // [2, 4]

        int[] arr2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int target2 = 15;
        System.out.println(java.util.Arrays.toString(findSubarray(arr2, target2))); // [1, 5]

        int[] arr3 = {5, 3, 4};
        int target3 = 2;
        System.out.println(java.util.Arrays.toString(findSubarray(arr3, target3))); // [-1]
    }
}
