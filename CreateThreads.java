class ExtendThread extends Thread
{
    public void run()
    {
        for(int i = 1; i <= 5; i++)
        {
            System.out.println("thread(extends):" +Thread.currentThread().getName()+"_Iteration"+i);
        }
    }
}
class Imp1Runnable implements Runnable
{
    public void run()
    {
              for(int i = 1; i <= 5; i++)
        {
            System.out.println("thread(runnable):" +Thread.currentThread().getName()+"_Iteration"+i);
        }
    }
}
public class CreateThreads
{
    public static void main(String[]args)
    {
        ExtendThread t1= new ExtendThread();
        t1.setName("thread - EXtend");
        t1.start();
        Thread t2 = new Thread(new Imp1Runnable());
        t2.setName("thread - Runnable");
        t2.start();
    }
}