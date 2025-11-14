import java.util.Objects;
import java.util.Random;
import java.util.Scanner;
public class hilow {

    Scanner input = new Scanner(System.in);

    public static String Guessin(int guess, int rannumber){
        if (guess > rannumber) {
            return "high";
        }
        if (guess < rannumber){
            return "low";
        }else{
            return "correct!";
        }

    }
    public static void replay(int points){
        Scanner input = new Scanner(System.in);
        System.out.println("you have: " + points + " points left!");
        if (points == 0) System.exit(0);
        System.out.println("Do you want to replay? $ ");
        String q = input.nextLine();
        if (q.equals("Yes")){
            main();
        }else{
            System.exit(0);
        }
    }
   public static void main(){
        Random rand = new Random();
        int points = 1000;
        Scanner input = new Scanner(System.in);
        int rannumber = rand.nextInt(15);
        System.out.println("you have " + points + " points and get more by guessing the number right");
        System.out.println("Enter bet $ ");
        int pointbet = input.nextInt();
        if (pointbet > points) System.exit(0);
        for (int i = 0; i < 3; i++) {
            System.out.println("Enter Guess$ " + rannumber);
            int guess = input.nextInt();
            System.out.println(Guessin(guess, rannumber));
            String outcome = Guessin(guess, rannumber);
            if (outcome.equals("correct!")){
                points = points * 2;
                replay(points);
            }
        }
        points = points - pointbet;
        replay(points);
    }

}
