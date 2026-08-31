import java.util.Scanner;

public class Array_Project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many days are you willing to count for? --> ");
        int days = sc.nextInt();
        int sum = 0;
        for(int i  = 1; i<= days ; i++){
            System.out.println("Enter the temperature for " + i +"th day: ");
            int currenttemp = sc.nextInt();
            sum = sum + currenttemp;
        }
        int average_temp = (sum) / days;
        System.out.println("Brother average temp of the days you entered is : " + average_temp);
    }
}
