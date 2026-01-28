import java.util.Scanner;
public class Problem5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the side of the triangle: ");
        double side = input.nextInt();
        System.out.print("Please enter the height of the triangle: ");
        double height = input.nextInt();
        double area = Math.sqrt(3)/4 *side*side;
        double volume = area * height;
        System.out.printf("The area is %.2f\n", area);
        System.out.printf("The volume is: %.2f", volume);

    }
}
