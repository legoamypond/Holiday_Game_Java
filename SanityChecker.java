public class SanityChecker{
    private int sanityPoints;

    public SanityChecker(){
    }

    public void chooseOutput(int sanityPoints){
        if(sanityPoints < 100){
            System.out.println("You have "+ sanityPoints+ " Points!!!! YOU NEED MORE");
        }
        else{
            System.out.println("You have " + sanityPoints+ " points!!! YAYYY YOU HAVE ENOUGH");
        }
    }
}