public class Assaignment_4_Sum_100 {
    public static void main(String[]args){
        int number;
        int sum;

        number = 100;
        sum = 0;

        for (int i=1; i <= number; i++){
            sum += i;
        }
        System.out.println("The sum of 1 to 100: " + sum);
    }
}
