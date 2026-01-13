import java.util.*;
public class Array_Practise {
    // Array is more like a collection of same type of data-type instead of creating more variables!!
    // One Dimensional array
    // Multiple Dimensional Array
    public static void main(String[] args) {
        int[] marks;
        marks = new int[5];
        for(int i =0;i<5;i++){
            marks[i]=i;
        }
        System.out.println(Arrays.toString(marks));

    }
}
