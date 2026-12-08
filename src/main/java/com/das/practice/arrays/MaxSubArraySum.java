package com.das.practice.arrays;

import java.util.Scanner;

public class MaxSubArraySum {

    // brute force approach
    public static int maxSubArrSumBrute(int[] arr) {

        int maxSum = Integer.MIN_VALUE;
        int n = arr.length;
        for (int low = 0; low < n; low++) {
            int currSum = 0;
            for (int high = low; high < n; high++) {
                currSum += arr[high];
                maxSum = Math.max(currSum, maxSum);
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(maxSubArrSumBrute(arr));

        /*Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int q = sc.nextInt();
            while (q-- > 0) {
                sc.nextInt();
            }

            System.out.println(maxSubArrSumBrute(arr));
        }*/
    }
}