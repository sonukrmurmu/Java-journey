class Solution {
    public static void main(){

    }
    public int reverse(int x) {
        int rev = 0;
        int r = 0;
        for(;x!= 0;){
            r = x%10;
            x /= 0;
               if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && r > 7)) {
            return 0;
        }
        if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && r < -8)) {
            return 0;
        }
        rev = (rev*10)+r;
    }

        return rev;
    }
}