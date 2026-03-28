public class ThreadLifecycle
{
    public static void main(String[]args)throws InterruptedException
    {
        Thread Thread = new Thread();
        try
        {
            System.out.println("Inside Thread - state:RUNNING");            
            Thread.sleep(500);
            System.out.println("After sleep - state:RUNNING(resumed)");
        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
        System.out.println("1.Start after creation:"+Thread.getState());
        Thread.start();
        System.out.println("2.Start after start():"+Thread.getState());
        Thread.sleep(1000);
        System.out.println("3.state during sleep():"+Thread.getState());
        Thread.join();
        System.out.println("4.state after finish:"+Thread.getState());        
    }
}