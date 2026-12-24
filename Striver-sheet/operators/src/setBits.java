public class setBits {
    //check the number of set bits in a num
    // approach 1 : use for loop , add counter , do right shift and cehck for set bit each time
    //approach 2 : use n -= n & -n
    static void main() {
        int n = 555;
        System.out.println(Integer.toBinaryString(n
        ));
        numberOfSetBits(n);
    }

    private static void numberOfSetBits(int n) {
        int counter = 0;
         while(n > 0){
             counter ++ ;
//             n -= n & -n ;

//             Brian Kernighan's algorithm
            n =   n & ( n -1);
         }
        System.out.println(counter);
    }
}
