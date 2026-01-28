import java.util.Scanner;
public class Problem4 {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Please enter the radius of the cylinder: ");
double radius = input.nextInt();
    System.out.print("Please enter the lenght of the cylinder: ");
    double len = input.nextInt();
double area = radius*radius*Math.PI;
double volume = area*len;
    System.out.printf("The area is %.2f\n", area);
    System.out.printf("The volume is: %.2f", volume);

}
}
