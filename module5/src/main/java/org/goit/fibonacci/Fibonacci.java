package org.goit.fibonacci;

public class Fibonacci {

    public int recursive(int number) {
        if (number <= 1) {
            return number;
        }

        return recursive(number - 1) + recursive(number - 2);
    }

    public int iterative(int number) {
        if (number <= 1) {
            return number;
        }

        int prev = 0;
        int current = 1;

        for (int i = 2; i <= number; i++) {
            int next = prev + current;
            prev = current;
            current = next;
        }
        return current;
    }

    public int dynamicProgramming(int number) {
        if (number <= 1) {
            return number;
        }

        int[] dp = new int[number + 1];
        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= number; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[number];
    }
}
