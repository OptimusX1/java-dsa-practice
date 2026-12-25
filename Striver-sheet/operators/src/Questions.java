public class Questions {

    static void main() {
        // 1. odd or even
//        System.out.println(checkOddOREven(8));

        //2. find single num in a
        // duplicate  array, Where every num is in even state , one num is in single
        int[] arr2 = {1, 2, 3, 4, 4, 5, 6};
//        byte a = 500;
//        System.out.println(500);

//      Question 8 : every num is repeating 3 times  expect 1 number , find that num
        int[] arr = {2, 2, 3, 2, 7, 7, 8, 7, 8, 8};
//        System.out.println("unique : " + unique(arr));


        //que 9 : find the nth magic - give a num n , have to find the multiples of 5 of that binary numbers
//        magicNumber(5);

        // Q10 : number of digits
// Q12 : find whether the num is power of 2 or not
//        powerOf2(0);

//        Q 13 : find the a power b  ex: 2 power 6
//        power(3,9);

// Question 15 :
      int value = findXORFromZeroToA(9);
//        System.out.println(value);
//Question 16 : find XOR of a to b
// do the xor of 0 to b , and do XOR of 0 to (a - 1) --> subract this
        int mainValue = findXORFromAToB(3, 9);
        System.out.println(mainValue);

    }

    private static int findXORFromAToB(int a , int b) {
        int xorFromZeroToB  = findXORFromZeroToA(b);
        int xorFromZeroToBeforeA  = findXORFromZeroToA(a-1);
        int rangeXOR  = xorFromZeroToB ^ xorFromZeroToBeforeA;   // How ^
//        System.out.println(value3);

        return  rangeXOR;
    }

    private static int findXORFromZeroToA(int n) {
        if (n % 4 == 0)
            return n;
        else if(n % 4 == 3 )
            return  0;
        else if (n % 4 == 2 ) {
            return  n + 1;
        }
        else
            return  1;
    }

    private  static  void  power(int base, int power){
       int last = 0;
       int ans = 1 ;
       base = 3 ;
       while( power > 0){
           last = power & 1 ;
           if (last == 1){
               ans = ans * base;
           }

           base = base * base ;
           power = power >> 1 ;

       }
        System.out.println(ans);
}

    private static void powerOf2(int n) {
        // exception case : fix for n =0 ;
        boolean what = ( n & (n-1) )== 0;
        System.out.println("Value : " + what);
    }

    private static void magicNumber(int n) {
        int last = 0, base = 5,  ans = 0;

        while(n > 0 ){
            last = n & 1;
            ans = last * base + ans;
            base = base * 5;
            n = n >> 1 ;

        }
        System.out.println("Magic Number : " + ans);
    }

    static int unique(int[] arr) {

        int n = arr.length;
        int unique = 0;
        for (int bit = 0; bit < 32; bit++) {
            int sum = 0;
            for (int item = 0; item < n; item++) {
//                col 1 : you add the last - 0      &
                //col 2 : you add the last - 1 bit    >> &
                //col 3 : you add the last - 2 bit    >> &
                //col 4 :


                // get the set bit of that col and add it
                int temp = (arr[item] >>> bit) & 1;
                sum += temp;

            }
            if (sum % 3 == 1) {
                unique = unique | (1 << bit);
            }

        }
        return unique;
    }

    private static boolean checkOddOREven(int n) {
        return (n & 1) == 1;
    }

    private static int findDuplicate(int[] arr2) {
        int duplicate = 0;
        int n = arr2.length;
        for (int i = 0; i < n; i++) {
            duplicate &= arr2[i];
        }
        return duplicate;
    }


}

