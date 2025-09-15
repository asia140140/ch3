import java.util.Scanner;


public class converttime{
    
    public static void main(String[] args){
        
        int hour;
        int minute;
        int second;
        
        final int SECOND_PER_HOUR=3600;
        final int SECOND_PER_MINUTE=60;
        
        
        Scanner in= new Scanner(System.in);
        
        System.out.println("Enter an integer of seconds:");
        second=in.nextInt();
        
        hour=second/SECOND_PER_HOUR;
        minute=(second%SECOND_PER_HOUR)/SECOND_PER_MINUTE;
        second=(second%SECOND_PER_HOUR)%SECOND_PER_MINUTE;
     
         System.out.printf("%,d hour, %,d minute, %,d second", hour, minute, second);
    }
}