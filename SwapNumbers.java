import java.util.Scanner;
public class SwapNumbers 
{
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter first no :");
        int a = s.nextInt();

        System.out.println("Enter second no: ");
        int b = s.nextInt();

        System.out.println("Before Swapping  a: "+ a +", b: "+ b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After Swapping a: "+ a +", b :"+ b);
    }
} 