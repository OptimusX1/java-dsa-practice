//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//
//      pattern1(5);
//    System.out.println();
//      pattern2(5);
//    System.out.println();
//      pattern3(5);
//    System.out.println();
//      pattern4(5);
//    System.out.println();
//      pattern5(5);
//    System.out.println();
//      pattern6(5);
//    System.out.println();
//      pattern7(5);
//    System.out.println();
//      pattern8(5);
//    System.out.println();
//    StriverPattern7(5);
//    System.out.println();
//    StriverPattern8(5);
//    System.out.println();
//pattern11(2);
//pattern11Optimised(5);
//    pattern12(5);
// pattern13(5);
//    pattern14(5);
//    pattern15(5);
//      pattern16(5);
//    pattern17(5);
//    pattern18(5);
//    pattern18StriverApproach(5);
//    pattern19(5);
//pattern20(5);
//*****
//*   *
//*   *
//*   *
//*****
pattern21(5);

}

private void pattern21(int n) {
   // row 1 , row ( n ) , col 1 , col ( n -1 )
    for (int row = 1; row <= n; row++) {
        for (int col = 1; col <= n ; col++) {
            if (row == 1 | row == n | col == 1 || col == n)
                System.out.print("*");
            else
                System.out.print(" ");
        }
        System.out.println();
    }
}

private void pattern20(int n) {

    for (int row  = 1; row  <= 2*n - 1; row ++) {

        int numofCols = row > n ? 2*n - row : row;
        int numOfSpaces = row > n ? ( 2*row - 2*n) : ( 2*n - 2*row) ;

        //star1
        for (int col = 1; col <= numofCols ; col++) {
            System.out.print("*");
        }
        //spaces
        for (int spaces = 1; spaces <= numOfSpaces; spaces++) {
            System.out.print(" ");
        }
        //star2
        for (int col = 1; col <= numofCols ; col++) {
            System.out.print("*");
        }

        System.out.println();
    }


}

private void pattern19(int n) {

    int numOfSpaces = 0;
    for (int row  = 0; row  < n; row ++) {

        for (int col = 0; col < n - row ; col++) {
            System.out.print("*");
        }

        for (int spaces = 1; spaces <= numOfSpaces; spaces++) {
            System.out.print(" ");
        }

        for (int col = 0; col < n - row ; col++) {
            System.out.print("*");
        }

        numOfSpaces+=2;

        System.out.println();
    }

    numOfSpaces = 2*n - 2;
    for (int row = 5; row < 2*n ; row++) {
        //sec 2

        for (int col = 1; col <= row - n + 1 ; col++) {
            System.out.print("*");
        }

        for (int spaces = 1; spaces <= numOfSpaces; spaces++) {
            System.out.print(" ");
        }

        for (int col = 1; col <= row - n +1  ; col++) {
            System.out.print("*");
        }

        numOfSpaces-=2;

        System.out.println();
    }
}

private void pattern18StriverApproach(int n) {
    for (int row = 0; row < n; row++) {

        for (int charac = 'E' - row ; charac <= 'E'; charac++ ) {
            System.out.print((char)charac);
        }

        System.out.println();
    }
}

private void pattern18(int n) {
    for (int row  = 1; row  <= n; row ++) {

        for (int col = n-row+1; col <= n; col++) {
            System.out.print((char) ('A' + col - 1));
        }

        System.out.println();
    }
}

private void pattern17(int n) {
    for (int row  = 1; row  <= n; row ++) {

        for (int spaces = 1; spaces <= n-row ; spaces++) {
            System.out.print(" ");
        }
//        int totalcols = row + (row-1) ; // r1 - 1,  r2 - 3, r3 - 5
        for (int col = 1; col <= row; col++) {
            char forwardAlphabets = (char) ( 'A' + col - 1) ;
            System.out.print(forwardAlphabets) ;
        }

        for (int col = row - 1; col >= 1; col--) {
            char backwardAlphabets = (char) ( 'A' + col - 1) ;
            System.out.print(backwardAlphabets) ;
        }

        System.out.println();
    }
}

private void pattern16(int n) {
    for (int row  = 1; row  <= n; row ++) {

        for (int col = 1; col <= row; col++) {
            System.out.print((char) ('A' + row - 1));
        }

        System.out.println();
    }
}

private void pattern12(int n) {


    for (int row  = 1; row  <= n; row ++) {

        for (int col = 1; col <= row; col++) {
            System.out.print(col);
        }
        // Spaces
        for (int spaces = 1; spaces <= n-row ; spaces++) {
            System.out.print("  ");
        }
        for (int col = row; col >= 1; col--) {
            System.out.print(col);
        }
        System.out.println();
    }
}

private void pattern14(int n) {
    for (int row = n; row > 0  ; row--) {

        for (char col = 'A' ; col < 'A' + row   ; col++) {

            System.out.print(col );

        }
        System.out.println();
    }
}

private void pattern15(int n) {
    for (int row = 1; row <= n ; row++) {
        String value = "A";
        for (int col = 1; col <= row ; col++) {
            System.out.print((char) ( 'A' + (col - 1) ) );

        }
        System.out.println();
    }
}

void pattern13(int n ){
    int value = 1;
//    System.out.println("value outside for loop: " + value);
    for (int row = 1; row <= n; row++) {

//        System.out.println(value);
        for (int col = 1; col <= row ; col++) {

            System.out.print(value + " ");
            value++;

        }
//        value += 1;
        System.out.println();
    }
//    System.out.println("Value outside for loop " + value);
}

private void pattern11Optimised(int n) {
    for(int row = 1; row <= n; row++){
        int value = (row % 2 == 0)  ? 0 : 1;

        for(int col = 1; col <= row; col++){
            System.out.print(value + " ");
            if (col < row) System.out.print(" ");

            value = 1 - value;

        }System.out.println();
    }
}

private void pattern11(int n) {
    for(int row = 1; row <= n; row++){

        String rowType = (row % 2 == 0) ? "even" : "odd";

        for(int col = 1; col <= row; col++){
            if(rowType.equals("even")){
                if (col % 2 == 0) System.out.print("1 ");
                else System.out.print("0 ");
            }
            else if (col % 2 == 0) System.out.print("0 ");
            else System.out.print("1 ");

        }System.out.println();
    }
}

private void StriverPattern8(int n) {
    for(int row = 5; row >= 1; row--){
        int spaces = n - row;
        for (int space = 1; space <= spaces; space++) {
            System.out.print(" ");
        }
        for(int col = 1; col <=  ( 2*row) - 1; col++){

            System.out.print("*");

        }System.out.println();
    }
}

private void StriverPattern7(int n) {
    for(int row = 1; row <= n; row++){
        int spaces = n - row;
        for (int space = 1; space <= spaces; space++) {
            System.out.print(" ");
        }
        for(int col = 1; col <=  ( 2*row) - 1; col++){

            System.out.print("*");

        }System.out.println();
    }
}

private void pattern8(int n) {
    for(int row = 1; row <= n; row++){

        for(int col = 1; col <=  ( 2*row) - 1; col++){

            System.out.print("* ");

        }System.out.println();
    }
}

private void pattern7(int n) {
    for(int row = 1; row <= n; row++){
        for(int col = 1; col <= (n-row)+1; col++){

            System.out.print(col + " ");

        }System.out.println();
    }
}

private void pattern6(int n) {
    for(int row = 1; row <= n; row++){
        for(int col = 1; col <= (n-row)+1; col++){

            System.out.print(col + " ");

        }System.out.println();
    }
}

private void pattern5(int n) {
    for(int row = 1; row <= n; row++){
        for(int col = row; col <= n; col++){

            System.out.print("* " + " ");

        }System.out.println();
    }
}

private void pattern4(int n) {
    for(int row = 1; row <= n; row++){
        for(int col = 1; col <= row; col++){

            System.out.print(row + " ");

        }System.out.println();
    }
}

private void pattern3(int n) {
    for(int row = 1; row <= n; row++){
        for(int col = 1; col <= row; col++){

            System.out.print(col + " ");

        }System.out.println();
    }
}

private void pattern2(int n) {
    for(int row = 0; row < n; row++){
        for(int col = 0; col <= row; col++){

            System.out.print("* ");

        }System.out.println();
    }
}

private void pattern1(int n) {
    for(int i = 0; i<n; i++){
        for(int c = 0; c < n; c++){

            System.out.print("*");

        }System.out.println();
    }
}




