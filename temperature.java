import java.util.Scanner;


public class temperature{
    
    public static void main(String[] args){
        
        double C;
        double F;
        
        Scanner in= new Scanner(System.in);
        
        System.out.println("Enter a temperature in Celsius:");
        C=in.nextDouble();
        
        F=(C*9/5)+32;
         System.out.printf("%.1f C=%.1f F", C, F);
    }
}