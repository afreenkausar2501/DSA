package com.apnacollege.sigma5.resursionbasics.resursionpart01;

public class PrintPower {
    public static int power(int x, int n){
        // base case
        if (n == 0){
            return 1;
        }
        // int xm1 = power(x, n-1);
        // int xn = x * xm1;
        // return xn;


        return x * power(x, n-1);
    }
    
     public static void main(String[] args) {
         int x = 2;
         int n = 10;
         System.out.println(power(x, n));
     }
}
