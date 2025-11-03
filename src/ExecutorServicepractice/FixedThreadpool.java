package ExecutorServicepractice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FixedThreadpool {
    public static void main(String[] args){
        ExecutorService service = Executors.newFixedThreadPool(2);
        try {
            for(int i=0;i<7;i++){
                service.execute(new Work(i));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

class Work implements Runnable {
    private final int workId;

    public Work(int workId) {
       this.workId = workId;
    }

    public void run() {
        System.out.println("Task ID" + workId + "being executed by thread" + Thread.currentThread().getName());

        try{
            Thread.sleep(500);
        }
        catch (InterruptedException e){
            throw new RuntimeException(e);
        }
    }

}
