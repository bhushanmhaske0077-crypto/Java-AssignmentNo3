import java.util.Scanner;

public class DigitSum
{

    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number :");
        int no = sc.nextInt();
        int a=0;

        while (no != 0) 
        {
            a += no % 10;
            no = no / 10;
        }
        System.out.println("Sum of Digite in Number : " +a);

    }
}
