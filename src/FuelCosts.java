import java.util.Scanner;
public class FuelCosts {
    static void main() {
        //variables
        Scanner in = new Scanner(System.in);
        double dblGallonsInTank = 0.0;
        double dblMPG = 0.0;
        double dblPriceOfGas = 0.0;
        double dblCost = 0.0;
        double dblDistance = 0.0;
        String strTrash = "";
        boolean done = false;

        //processing
        //Gallons in tank
        do{
            System.out.println("Please enter the capacity of your gas tank in gallons: ");
            if (in.hasNextDouble()) {
                dblGallonsInTank = in.nextDouble();
                System.out.println("You inputed: " + dblGallonsInTank + " gallons in your tank");
                in.nextLine();
                done = true;
            } else {
                strTrash = in.nextLine();
                System.out.println("You entered: " + strTrash);
                System.out.println("Please run the program again with a valid option!");
            }
        } while (!done);
        done = false;
        strTrash = "";

        //MPG
        do {
            System.out.println("Please enter the average MPG on your car: ");
            if (in.hasNextDouble()) {
                dblMPG = in.nextDouble();
                System.out.println("You inputed: " + dblMPG + " MPG");
                in.nextLine();
                done = true;
            } else {
                strTrash = in.nextLine();
                System.out.println("You entered: " + strTrash);
                System.out.println("Please run the program again with a valid option!");
            }
        } while (!done);
        done = false;
        strTrash = "";

        //Price
        do {
            System.out.println("Please enter price of gas per gallon in $: ");
            if (in.hasNextDouble()) {
                dblPriceOfGas = in.nextDouble();
                System.out.println("You inputed: $" + dblPriceOfGas);
                in.nextLine();
                done = true;
            } else {
                strTrash = in.nextLine();
                System.out.println("You entered: " + strTrash);
                System.out.println("Please run the program again with a valid option!");
            }
        } while (!done);
        done = false;
        strTrash = "";

        //Cost formula
        dblCost = (100/dblMPG) * dblPriceOfGas;
        System.out.println("You can go 100 miles for $" + dblCost);

        //Distance formula
        dblDistance = (dblMPG * dblGallonsInTank);
        System.out.println("You can go " + dblDistance + " miles on a full tank of gas");
    }
}