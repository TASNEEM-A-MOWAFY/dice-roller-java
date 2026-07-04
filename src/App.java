import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Random rando = new Random();

        int sum = 0;
        int num_dice;

        System.out.print("lets roll the DICE!! Enter the # of dic to ROLL : ");
        num_dice = sc.nextInt();
        System.out.printf("Rolling %d Dice(s)....\n",num_dice);

        if (num_dice < 0){
            System.out.println("\n # of DICE must be greater than 0");
        }
        else {
            for (int i = 0 ; i < num_dice; i++) {
                int roll = rando.nextInt(1,7);
                System.out.println("You have rolled: "+roll);
                System.out.println(printdice(roll));
                sum+=roll;
            }
            System.out.print("Your Total Is: "+ sum
            );
            System.out.println("\nBye Bye");
        }

        sc.close();    
    }
    static String printdice(int roll){

        String dice1 = """
                     ---------
                    |         |
                    |    ●    |
                    |         |
                     ---------
                       """;

        String dice2 = """
                     ---------
                    |         |
                    |  ●   ●  |
                    |         |
                     ---------
                       """;    

        String dice3 = """
                     ---------
                    |  ●      |
                    |    ●    |
                    |      ●  |
                     ---------
                     """;    
                     
        String dice4 = """
                     ---------
                    | ●     ● |
                    |         |
                    | ●     ● |
                     ---------
                       """;      
                       
        String dice5 = """
                     ---------
                    | ●     ● |
                    |    ●    |
                    | ●     ● |
                     ---------
                       """;    

         String dice6 = """
                     ---------
                    | ●     ● |
                    | ●     ● |
                    | ●     ● |
                     ---------
                       """;  
                       
                       
        switch (roll) {
            case 1 -> { return dice1; }
            case 2 -> { return dice2; }
            case 3 -> { return dice3; }
            case 4 -> { return dice4; }
            case 5 -> { return dice5; }
            case 6 -> { return dice6; }
            default -> { return "NOT AVAILABLE"; }
                
        }
    
    }

}
