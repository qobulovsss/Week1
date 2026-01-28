import java.util.Scanner;
public class Problem7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the driving distance: ");
        double distance = input.nextInt();
        System.out.print("Please enter fuel efficiency: ");
        double efficiency = input.nextInt();
        System.out.print("Please enter the price: ");
        double price = input.nextInt();
        double cost=distance * price / efficiency;
        System.out.printf("The cost is %.2f\n", cost);

    }
    }