
package syn_thread;

 public class Food_Order {

    boolean foodReady = false;

    // Customer Thread
    synchronized void customer() {

        System.out.println("Customer: Waiting for food...");

        while (!foodReady) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Customer: Food received!");
    }

    // Chef Thread
    synchronized void chef() {

        System.out.println("Chef: Preparing food...");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        foodReady = true;

        System.out.println("Chef: Food is ready!");

        notify();

    }



    public static void main(String[] args) {

        Food_Order obj = new Food_Order();

        Thread t1 = new Thread(() -> {
            obj.customer();
        });

        Thread t2 = new Thread(() -> {
            obj.chef();
        });

        t1.start();
        t2.start();
    }
}
