import java.util.Arrays;
import java.util.Scanner;
public class Array_one {
    public static void main(String[] args) {
        int [] marks = new int[5];
        Scanner sc = new Scanner(System.in);
        for ( int i =0 ; i<marks.length;i++){
            System.out.println("Please enter value of " + i);
            marks[i] = sc.nextInt();
        }
        System.out.println("Now for printing an Array");
        System.out.println(Arrays.toString(marks));


    }
}
