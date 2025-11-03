package ExecutorServicepractice;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Singlethreadexecutor {

    public static void main(String[] args){
        ExecutorService service = Executors.newSingleThreadExecutor();

        try{
            for(int i = 0; i < 5; i++){
                service.execute(new Task(i));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

class Task implements Runnable {
    private final int taskId;

    Task(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void run() {
        System.out.println("Task with ID" + taskId + "being executed by Thread" + Thread.currentThread().getName());

        try{
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
