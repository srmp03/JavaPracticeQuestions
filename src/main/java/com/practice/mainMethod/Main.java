package com.practice.mainMethod;

import com.practice.arrays.ArraysPractice;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Core Java Practice!");

        System.out.println("\n--- Arrays Practice ---");
        int[] sampleArray = { 5, 2, 8, 1, 9, 2, 5 };

        System.out.println("Original Array: " + Arrays.toString(sampleArray));
        System.out.println("1. Maximum Element: " + ArraysPractice.findMaximum(sampleArray));
        System.out.println("2. Sum of Elements: " + ArraysPractice.calculateSum(sampleArray));
        System.out.println("3. Duplicates: " + ArraysPractice.findDuplicates(sampleArray));

        int[] sortedCheckArray = { 1, 2, 3, 4, 5 };
        System.out.println("4. Is sampleArray sorted? " + ArraysPractice.isSorted(sampleArray));
        System.out.println("   Is sortedCheckArray sorted? " + ArraysPractice.isSorted(sortedCheckArray));

        int[] arrayToReverse = { 10, 20, 30, 40 };
        System.out.println("5. Array before reverse: " + Arrays.toString(arrayToReverse));
        ArraysPractice.reverseArray(arrayToReverse);
        System.out.println("   Array after reverse: " + Arrays.toString(arrayToReverse));

        System.out.println("\n--- Basic Practice ---");
        int numberToCheck = 7;
        System.out.println(
                "1. Is " + numberToCheck + " even? " + com.practice.basicPractice.BasicPractice.isEven(numberToCheck));

        int factNumber = 5;
        System.out.println("2. Factorial of " + factNumber + " is: "
                + com.practice.basicPractice.BasicPractice.calculateFactorial(factNumber));

        String palindromeCheck = "Racecar";
        System.out.println("3. Is '" + palindromeCheck + "' a palindrome? "
                + com.practice.basicPractice.BasicPractice.isPalindrome(palindromeCheck));

        System.out.println("\n--- OOPs Practice ---");
        com.practice.ooPs.OOPsPractice.demonstrateOOPs();

        System.out.println("\n--- Data Structure Practice ---");
        com.practice.dataStructure.DataStructurePractice.demonstrateDataStructure();
    }
}
