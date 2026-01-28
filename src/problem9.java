import java.util.Scanner;
public class problem9 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Please enter the first number: ");
        int num1=input.nextInt();
        System.out.print("Please enter the second number: ");
        int num2=input.nextInt();
        System.out.print("Please enter the third number: ");
        int num3=input.nextInt();

        int min=Math.min(Math.min(num1, num2), num3);
        int max=Math.max(Math.max(num1, num2), num3);
        int mid=num1+num2+num3-min-max;
        System.out.print(min+" "+mid+" "+max);
        input.close();


    }
}