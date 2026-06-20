import java.util.Scanner;
import java.util.Random;

public class HighorLow {
    static void main() {
        //variables
        Random generator = new Random();
        int intRndNum = generator.nextInt(10) + 1;
        Scanner in = new Scanner(System.in);
        int intUserNum = 0;
        String strTrash = "";

        do{
            System.out.println("Please enter a number 1 - 10: ");
            if(in.hasNextInt()){
                intRndNum = generator.nextInt(10) + 1;
                intUserNum = in.nextInt();
                System.out.println("You chose: " + intUserNum + " the computer chose: " + intRndNum);
                if(intRndNum == intUserNum){
                    System.out.println("Congrats! You matched the computer!");
                }
                else{
                    System.out.println("Try Again!");
                }
            }
            else{
                strTrash = in.nextLine();
                System.out.println("You entered: " + strTrash);
                System.out.println("Please run the program again with a valid option!");
            }
        }while(intRndNum != intUserNum);

    }
}
