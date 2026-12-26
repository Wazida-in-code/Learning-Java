import java.util.Scanner;

public class Assignment_4_Swaping {
    public static void main(String[]args){
        float num1;
        float num2;
        float extra;

        Scanner input = new Scanner(System.in);
        System.out.println();
        System.out.print("Enter First Number: ");
        num1 = input.nextFloat();
        System.out.print("Enter Second Number: ");
        num2 = input.nextFloat();

        System.out.println();
        System.out.println("------------------------------->");
        System.out.println();

        System.out.println("Before Swaping First Number: " + num1);
        System.out.println("Before Swaping Second: " + num2);

        System.out.println("------------------------------>");
        extra = num1;
        num1 = num2;
        num2 = extra;

        System.out.println("After Swaping First Number: " + num1);
        System.out.println("After Swaping Second Number: " + num2);
    }
}
