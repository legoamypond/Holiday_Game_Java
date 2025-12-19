import java.util.Scanner;
public class main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Boolean isGamePlaying = true;
        SanityChecker checker = new SanityChecker();
        while(isGamePlaying){
            int points = 50;
            System.out.println("\nWelcome to Holiday rush!!\nThe goal of the game is to collect enough sanity to make it to christmas eve!\nIf you fail to collect enough, you will skip christmas for the year. But if you collect enough you will spend a wonderfull holiday with your family. You start with 50 sanity points");
            System.out.println("\nIts the last day of school and you have a few tasks to finish. You start the day, as always by waking up to your alarm. You have a test today, do you want to wake up early to study?(y/n)");
            String answerAlarm = input.nextLine();
            if (answerAlarm.equals("y")){
                points -= 10;
                System.out.println("Waking up early detracts from your sanity!");
                checker.chooseOutput(points);
            }
            else{
              points += 10;
                System.out.println("Not waking adds your sanity!");
                checker.chooseOutput(points);  
            }
            break;
        }
    }

}