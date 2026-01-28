import java.util.Scanner;

public class Problem8 {
    public static void main(){
        Scanner input= new Scanner(System.in);
        System.out.print("Enter four digit integer: ");
        int num=input.nextInt();
        int digit4=num%10;
        num/=10;
        int digit3=num%10;
        num/=10;
        int digit2=num%10;
        num/=10;
        int digit1=num%10;
        num/=10;

        int sum=digit1+digit2+digit3+digit4;

        System.out.print(digit1+" + "+digit2+" + "+digit3+" + "+digit4+" = "+sum);
        input.close();


    }
}