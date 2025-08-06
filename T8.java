


import java.math.BigInteger;
import java.util.Scanner;

class T8 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

       System.out.println("Enter T");

       int t = scn.nextInt();
       while( t>0){

        System.out.println("Enter n,K");  // purchase 
        int n = scn.nextInt();

         // different color 
        int k = scn.nextInt();

        if (k > n) {
            System.out.println(0);
            return;
        }

        int remaining = n - k;  // remaining after assigning 1 to each color

        /*
         * Example: n = 30, k = 7
         * After giving one to each color: 23 remaining
         * Formula becomes: C(n1 + k - 1, k - 1) = C(23 + 7 - 1, 7 - 1) = C(29, 6)
         */

        int num = remaining + k - 1;
        int r = k - 1;

        solve(num, r);
        t--;
      }
    }

  

    static void solve(int n, int r) {
        if (r > n - r) r = n - r; // symmetry optimization

        BigInteger numerator = BigInteger.ONE;
        BigInteger denominator = BigInteger.ONE;

        for (int i = 1; i <= r; i++) {
            numerator = numerator.multiply(BigInteger.valueOf(n - i + 1));
            denominator = denominator.multiply(BigInteger.valueOf(i));
        }

        System.out.println( "result " + numerator.divide(denominator));
        System.out.println();
    }


}
