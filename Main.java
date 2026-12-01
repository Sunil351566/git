class MyThread extends Thread
{
//constructor
MyThread()
{
super("Child Thread");
System.out.println("Child thread created");
}
//overriding run()method
public void run()
{
for(int i=1;i<=5;i++)
{
System.out.println("Child Thread:" +i);
try
{
Thread.sleep(500);
}
catch(InterruptedException e)
{
System.out.println(e);
}
}
}
}
public class Main
{
public static void main(String[]args)
{
//Creating Child thread object
MyThread t=new MyThread();
//Starting child thread
t.start();
//Main thread execution
for(int i=1;i<=5;i++)
{
System.out.println("Main Thread:" +i);
try
{
Thread.sleep(500);
}
catch(InterruptedException e)
{
System.out.println(e);
}
}
}
}
