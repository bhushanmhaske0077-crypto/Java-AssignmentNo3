import java.util.Scanner;

public class CountDigitNo 
{
    
    public static void main(String[] args)
    {
         Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number :");
        int no = sc.nextInt();
        int i = 0;
       
       
        for( i = 0;no!=0;i++)
        {
            no = no/10;
        }
        System.out.println("Digite Count is : "+i);
        

    }
}
