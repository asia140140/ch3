
import java.util.Scanner;
import java.util.Random;

public class guessmynumber{
    
    public static void main(String[] args){
        
        int guessednumber;
        
        
        Scanner in= new Scanner(System.in);
        
        System.out.println("I'm thinking of a number between 1 and 100"+
"(including both)"+". Can you guess what it is?");

 System.out.println("Type a number:");
  guessednumber=in.nextInt();
 System.out.println("Your guess is:\n"+  guessednumber );

 
 
 
System.out.println("The number I was thinking of is:"); 
    Random random = new Random();
        int number = random.nextInt(100) + 1;
        System.out.println(number);
 
  
 System.out.println("You were off by:");
       System.out.println(guessednumber-number);
}
}