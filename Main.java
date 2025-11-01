public class Main {
    public static void main(String[] args) {
        Thread chicken = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Курица");
            }
            try {
                Thread.sleep(100);
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        } );
        Thread egg = new Thread(() -> {
            for (int i = 0; i < 5; i++){
                System.out.println("Яйцо");
                try {
                    Thread.sleep(100);
                }
                catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        } );
        chicken.start();
        egg.start();

        try {
            chicken.join();
            egg.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (!chicken.isAlive()) {
            System.out.println("Курица появилась раньше");
        }
        else {
            System.out.println("Яйцо появилось раньше");
        }
     }
}