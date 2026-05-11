package com.practice.arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ArraysPractice {

    // 1. Find the maximum element in an array
    public static int findMaximum(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // 2. Reverse an array in-place
    public static void reverseArray(int[] arr) {
        if (arr == null)
            return;
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // 3. Calculate the sum of all elements in an array
    public static int calculateSum(int[] arr) {
        if (arr == null)
            return 0;
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    // 4. Find duplicates in an array
    public static Set<Integer> findDuplicates(int[] arr) {
        Set<Integer> duplicates = new HashSet<>();
        Set<Integer> seen = new HashSet<>();
        if (arr != null) {
            for (int num : arr) {
                if (!seen.add(num)) {
                    duplicates.add(num);
                }
            }
        }
        return duplicates;
    }

    // 5. Check if an array is sorted in ascending order
    public static boolean isSorted(int[] arr) {
        if (arr == null || arr.length <= 1)
            return true;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

}
