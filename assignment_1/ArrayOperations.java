package assignment_1;

import java.util.Arrays;

public class ArrayOperations {

    // Question 1: Clone an array
    public static int[] cloneArray(int[] arr) {
        return arr.clone();
    }

    // Question 3: Remove a specific element from an array
    public static int[] removeSpecificElement(int[] arr, int target) {
        int count = 0;
        for (int x : arr) {
            if (x == target) count++;
        }
        int[] result = new int[arr.length - count];
        int idx = 0;
        for (int x : arr) {
            if (x != target) {
                result[idx++] = x;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] original = {10, 20, 30, 20, 40};
        System.out.println("Q1 Cloned: " + Arrays.toString(cloneArray(original)));
        System.out.println("Q3 Removed 20: " + Arrays.toString(removeSpecificElement(original, 20)));
    }
}
