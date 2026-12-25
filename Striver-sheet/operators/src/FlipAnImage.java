import java.util.Arrays;

class Solution {
    static void main() {
        int[][] image = { {1,1,0},{1,0,1},{0,0,0}};
        System.out.println(Arrays.deepToString(image));
        int [][] flippedImage = flipAndInvertImage(image);

        System.out.println(Arrays.deepToString(flippedImage));
    }
   static public int[][] flipAndInvertImage(int[][] image) {

       for (int row  = 0; row  < image.length; row ++) {
           int n = image[row].length ; // 3

           for (int col = 0; col < ( n + 1 )/2 ; col++) {
               if (image[row][col] == image[row][n-col-1]){

                   image[row][n-col-1]  =  image[row][col] ^ 1;
                   image[row][col] = (1 - image[row][n-col-1] ) ^ 1;
               }
           }
       }
        return image;
    }
}