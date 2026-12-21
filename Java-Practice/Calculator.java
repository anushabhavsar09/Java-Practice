import java.util.*;
public class Calculator
{
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter first no: ");
        double no1 = s.nextDouble();

        System.out.println("Enter second no: ");
        double no2 = s.nextDouble();

        System.out.println("1. Addition :");
        System.out.println("2. Subtraction :");
        System.out.println("3. Multiplication: ");
        System.out.println("4. Division");
        int choice = s.nextInt();

        switch(choice) {
            case 1: 
                System.out.println("result is :"+(no1+no2));
                break;
            case 2: 
                System.out.println("result is :"+(no1-no2));
                break;
            case 3: 
                System.out.println("result is :"+(no1*no2));
                break;
            case 4:
                if(no2 != 0)
                {
                System.out.println("result is :" + (no1 / no2));
                }
                else 
                {
                    System.out.println("can't be divided by zero");
                }
                break;
            default:
                System.out.println("Invalid choice");
                break;
        }
        s.close();
    }
}
