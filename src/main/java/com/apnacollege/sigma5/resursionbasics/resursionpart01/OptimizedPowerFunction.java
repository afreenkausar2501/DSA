package com.apnacollege.sigma5.resursionbasics.resursionpart01;

public class OptimizedPowerFunction {
   
    public static int optimizedPower(int a, int n){
        // base case
        if (n == 0){
            return 1;
        }
        int halfPower = optimizedPower(a, n/2); // O(log n)
        int halfPowerSq = halfPower * halfPower;

        // n is odd
        if (n % 2 != 0){
            halfPowerSq = a * halfPowerSq;
        }
        return halfPowerSq;
    }
    
     public static void main(String[] args) {
         int a = 2;
         int n = 5;
         System.out.println(optimizedPower(a, n));
     }
}