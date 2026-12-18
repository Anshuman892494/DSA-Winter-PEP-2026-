import java.util.Arrays;

public class MissingNumber {
    // Input- {1,0,3,6}
    // Output - {0,1,2,3,4,5,6}

    public static int[] fillMissingNumbers(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }

        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        int[] result = new int[max - min + 1];
        for (int i = 0; i < result.length; i++) {
            result[i] = min + i;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 0, 3, 6 };
        int[] output = fillMissingNumbers(arr);
        System.out.println(Arrays.toString(output));
    }
}
