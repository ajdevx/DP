 import java.util.*;
 //tabulation
 class Fibonachi3 {
    static int n = 3;
    static int[] dp = new int[n+1];

    static int fib(int num){
        if(num == 0 || num ==1 ) return dp[num];
        
        for(int i =2; i<=num; i++){
            dp[i] = dp[i-1] + dp[i-2];

        }
        return dp[num];
    }
    public static void main(String[] args) {
        //add base case in dp array
        dp[0] = 0;
        dp[1] = 1;
        System.out.println(fib(n));
    }
}
