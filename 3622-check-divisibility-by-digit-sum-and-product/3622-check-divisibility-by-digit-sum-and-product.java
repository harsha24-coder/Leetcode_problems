class Solution {
    public boolean checkDivisibility(int n) {
        int sum = 0, mul = 1;
        boolean val = false;
        int N = n;
        while(N != 0){
            int num = N % 10;
            sum = sum + num;
            mul = mul*num;
            N = N /10;
        }
        int number = sum + mul;
        if(n % number == 0){
            val = true;
        }
        return val;
    }
}