class Task implements Runnable {
    public void run() {
        System.out.printIn("Runnable task running");
    }
}

public class TestRunnable {
    public static void main(String[] args) {
        Thread t = new Thread(new Task());
        t.start();
    }
}