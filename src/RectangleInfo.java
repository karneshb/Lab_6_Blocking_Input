import java.util.Scanner;
import static java.lang.Math.sqrt;

public class RectangleInfo {
    static void main() {
        //variables
        Scanner in = new Scanner(System.in);
        double dblLength = 0.0;
        double dblHeight = 0.0;
        double dblPerimeter = 0.0;
        double dblDiagonal = 0.0;
        String strTrash = "";
        boolean done = false;

        //Processing
        do {
            System.out.println("Please enter the length of the rectangle: ");
            if (in.hasNextDouble()) {
                dblLength = in.nextDouble();
                System.out.println("You inputed: " + dblLength);
                in.nextLine();
                done = true;
            } else {
                strTrash = in.nextLine();
                System.out.println("You entered: " + strTrash);
                System.out.println("Please run the program again with a valid option!");
            }
        }while (!done);

        done = false;
        strTrash = "";

        do {
            System.out.println("Please enter the height of the rectangle: ");
            if (in.hasNextDouble()) {
                dblHeight = in.nextDouble();
                System.out.println("You inputed: " + dblHeight);
                in.nextLine();
                done = true;
            } else {
                strTrash = in.nextLine();
                System.out.println("You entered: " + strTrash);
                System.out.println("Please run the program again with a valid option!");
            }
        }while (!done);
        done = false;
        strTrash = "";

        //perim formula
        dblPerimeter = (2 * dblLength) + (2 * dblHeight);
        System.out.println("The perimeter of the rectangle is: " + dblPerimeter);

        //diagonal formula
        dblDiagonal = sqrt((dblLength * dblLength) + (dblHeight * dblHeight));
        System.out.println("The diagonal of the rectangle is: " +dblDiagonal);

    }
}
