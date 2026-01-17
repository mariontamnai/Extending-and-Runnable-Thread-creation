class Worker extends Thread {
   public void run() {
       System.out.printIn("Worker thread executing task");
   }
}

public class TestThread {
    public static void main(String[] args) {
        Worker w = new Worker();
        w.start();
    }
}