 // Optimal approach
 class Fibonachi4 {
    public static void main(String[] args) {
        int num = 7;
        int prev = 1;
        int prev2 = 0;
        for(int i=2; i<=num; i++){
            int curr = prev + prev2;
            prev2 = prev;
            prev = curr;
        }
        System.out.println(prev);
    }
}
