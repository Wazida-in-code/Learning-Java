import java.util.Scanner;

public class Assaignment_4_Factorial {
    public static void main(String[]args){
        int number;
        int fact;
       Scanner input = new Scanner(System.in);

       System.out.print("Enter any number: ");
       number = input.nextInt();
       fact = 1;

       for(int i=1; i <= number; i++){
        fact *= i;
       }
       System.out.println("Factorial number is: " + fact);
    }
}
