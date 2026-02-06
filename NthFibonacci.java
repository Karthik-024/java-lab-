import java.util.Scanner;
class NthFibonacci
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entre the number:");
        int n= sc.nextInt();
        int a=0,b=1,c;
        if (n==1)
        {
            System.out.println("NthFibonacci number is:"+a);
        }
        else if (n==2)
        {
            System.out.println("NthFibonacci number is:"+b);
        }
        else
        {
            for(int i=3;i<=n;i++)
            {
                c=a+b;
                a=b;
                b=c;
            }
            System.out.println("NthFibonacci number is:"+b);
        }
    }
}