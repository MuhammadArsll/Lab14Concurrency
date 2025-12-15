import java.util.concurrent.CopyOnWriteArrayList;

class ListTask extends Thread {
    CopyOnWriteArrayList<String> list;

    ListTask(CopyOnWriteArrayList<String> list) {
        this.list = list;
    }

    public void run() {
        list.add(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getName() + " added data");
    }
}

public class Task3 {
    public static void main(String[] args) throws InterruptedException {
        CopyOnWriteArrayList<String> sharedList = new CopyOnWriteArrayList<>();

        Thread t1 = new ListTask(sharedList);
        Thread t2 = new ListTask(sharedList);
        Thread t3 = new ListTask(sharedList);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final List: " + sharedList);
    }
}
