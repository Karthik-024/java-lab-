import java.util.Scanner;

class SlidingWindowMaximum
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter array size:");
        int n = sc.nextInt();
        int[]nums = new int[n];
        
        System.out.print("Enter"+n+" array elements:");
        for(int i=0;i<n;i++)
        {  
            nums[i]=sc.nextInt();
        }
        System.out.print("Enter window size:");
        
        int k = sc.nextInt();
        
        int[]result = new int[n-k+1];
        
        for(int i=0;i<n-k;i++)
        {  
            int max=nums[i];
            for(int j=i;j<i+k;j++)
            {
                if(nums[j]>max)
                {
                    max=nums[j];
                }
            }
            result[i]=max;
        }
        System.out.print("Sliding window maximum:");
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i]+"");
        }
    }
}
