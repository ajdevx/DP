class Fibonachi{
    //here we are getting fibonacci on the base of zero based indexing
    static int  fib (int n){
        if(n == 0 || n == 1) return n;
        int left = fib(n-1);
        int right = fib(n-2);
        return left + right;
    }
    public static void main(String[] args) {
       System.out.println(fib(6)); 
    }
}