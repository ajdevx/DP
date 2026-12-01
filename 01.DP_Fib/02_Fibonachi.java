// memorization in dp 
import java.util.*;
class Fibonachi2 {
    static  int n = 6;
    static int [] dp = new int[n+1];
    static int fib(int n){
        if(n == 0 || n == 1) return n;
        if(dp[n]!= -1) return dp[n];

        int left = fib(n-1);
        int right = fib(n-2);
        dp[n] = right+ left;
        return dp[n];
    }
    public static void main(String[] args) {
        
       
        Arrays.fill(dp,-1);
       System.out.println( fib(n));
    }
    
}
