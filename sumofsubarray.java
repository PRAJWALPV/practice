import java.util.Arrays;

 

public class sumofsubarray {

    public static int[] findSubarray(int[] arr, int target) {

        int left = 0;

        int currentSum = 0;

        for (int right = 0; right < arr.length; right++) {

            currentSum += arr[right];

            while (currentSum > target) {

                currentSum -= arr[left];

                left++;

            }

            if (currentSum == target) {

                return new int[]{left + 1, right + 1}; // 1-based indices

            }

        }

        return new int[]{-1};

    }
}