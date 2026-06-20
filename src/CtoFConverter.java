import java.util.Scanner;
public class CtoFConverter {
    void main() {
        //variables
        Scanner in = new Scanner(System.in);
        double dblUserTemp = 0.0;
        double dblConvertedTemp = 0.0;
        String strTrash = "";
        boolean done = false;

        //processing

        do {
            System.out.println("Please enter the temp in Celsius you would like to convert: ");
            if(in.hasNextDouble()){
                dblUserTemp = in.nextDouble();
                System.out.println("You inputed: " + dblUserTemp);
                in.nextLine();
                if (dblUserTemp == 0.0){
                    System.out.println("You are at freezing Temp! 32 degrees fahrenheit!");
                }
                else if (dblUserTemp == 100) {
                    System.out.println("You are at boiling Temp! 212 degrees fahrenheit!");
                }
                else{
                    dblConvertedTemp = (dblUserTemp * 1.8)+32;
                    System.out.println("Your temp in fahrenheit is: " + dblConvertedTemp);
                }

                done = true;
            }
            else{
                strTrash = in.nextLine();
                System.out.println("You entered: " + strTrash);
                System.out.println("Please run the program again with a valid option!");
            }

        }while(!done);
    }
}