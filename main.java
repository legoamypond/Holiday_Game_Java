import java.util.Scanner;
public class main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Boolean isGamePlaying = true;
        SanityChecker checker = new SanityChecker();
        Boolean pass = false;
        while(isGamePlaying){
            int points = 50;
            System.out.println("Enter name: ");
            String name = input.nextLine();
            System.out.println("Hello "+ name +"!!!\nWelcome to Holiday rush!!\nThe goal of the game is to collect enough sanity to make it to christmas eve!\nIf you fail to collect enough, you will skip christmas for the year. But if you collect enough you will spend a wonderfull holiday with your family. You start with 50 sanity points");
            System.out.println("\nIts the last day of school and you have a few tasks to finish. You start the day, as always by waking up to your alarm. You have a test today, do you want to wake up early to study?(y/n)");
            String answerAlarm = input.nextLine();
            if (answerAlarm.equals("y")){
                points -= 10;
                pass = true;
                System.out.println("\nWaking up early detracts from your sanity!");
                checker.chooseOutput(points);
            }
            else{
              points += 10;
                System.out.println("\nNot waking adds your sanity!");
                checker.chooseOutput(points);  
            }
            System.out.println("\nYou have two options for breakfast today. Cookies(co) or Carrots(ca). Enter what you want. (co/ca)");
            String breakie = input.nextLine();
            if (breakie.equals("co")){
                points -= 10;
                System.out.println("\nTSK TSK TSK, you will suagar crash later. You will loose sanity");
                checker.chooseOutput(points);
            }
            else if (breakie.equals("ca")){
                points += 10;
                System.out.println("\nWise choice! You won't crash later. Plus you gain sanity!");
                checker.chooseOutput(points);
            }
            else{
                points -= 10;
                System.out.println("That was not an option, so you skip breakfast and loose sanity!");
                checker.chooseOutput(points);
            } 
            if(pass == true){
                System.out.println("\nYou go to school and take your test. Studying that extra bit lets you pass the test! You gain sanity!!");
                points += 40;
                checker.chooseOutput(points);
            }
            else{
                System.out.println("\nYou go to school and take your test. Since you did not wake up early to review you faill your test and loose sanity!!");
                points -= 10;
                checker.chooseOutput(points);
            }
            System.out.println("\nAfter school you need to go to the mall to get a very importent present for your mom. Do you take the back roads(br) or highway(hw)? (br/hw)");
            String traffic = input.nextLine();
            if(traffic.equals("br")){
                System.out.println("\nYou do not hit traffic on the way to the mall and get the present!! Giving you sanity!!");
                points += 10;
                checker.chooseOutput(points);
            }
            else if(traffic.equals("hw")){
                System.out.println("\nYou hit traffic on the way to the mall and don't get the present!! Loosing your sanity!!");
                points -= 10;
                checker.chooseOutput(points);
            }
            else{
               System.out.println("\nThe GPS does not understand and takes you to the highway. You hit traffic on the way to the mall and don't get the present!! Loosing your sanity!!");
                points -= 10;
                checker.chooseOutput(points); 
            }
                System.out.println("\nIt is the end of the day! Lets see if you have enough sanity");
                if(points<100){
                    System.out.println("You don't have enough!!! Would you like to play again?(y/n)");
                    String again = input.nextLine();
                    if(again.equals("n")){
                        isGamePlaying = false;
                    }
                }
                else if(points >= 100){
                    System.out.println("You have " + points + ", enough and win!! Would you like to play again? (y/n)");
                    String again = input.nextLine();
                    if(again.equals("n")){
                        isGamePlaying = false;
                    }
                }
        }
    }

}