import java.lang.*;
import java.util.*;

class KeybRead {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        
        int a, b, c;

        System.out.println("Enter the numbers for a and b ");

        a = s.nextInt();
        b = s.nextInt();

        System.out.println("The sum of the two numbers is " + (a+b)); 

    }

}
