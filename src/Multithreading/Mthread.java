package Multithreading;

class thread1 implements Runnable{

    @Override
    public void run() {
        System.out.println("Thread 1 using Runnable");
    }
}

class thread2 extends Thread {
    @Override
    public void run() {
        System.out.println("Thread 2 using Thread");
    }
}
public class Mthread {

    public static void main(String Args[]){
        Thread t1 = new Thread(new thread1());
        Thread t2 = new thread2();

        t1.start();
        t2.start();

        //This will get printed first as main thread is executed first
        System.out.println("Main function");
    }
}
