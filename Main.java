// import java.util.*;

// public class Main {
//     public static void main(String[] args) {
       
        // Map<Number, String> m = new HashMap<>();
        // m.put(1, "One");
        // m.put(2, "Two");
        // m.put(3, "Three");

        // System.out.println(m.get(1)); // Outputs: One
        // System.out.println(m.get(2)); // Outputs: Two   


//         List<String> list = new ArrayList<>();

//         list.add("Apple");
//         list.add("Banana");
//         list.add("Cherry");
//         list.add("Date");
//         list.add("Elderberry");

//          Iterator<String> iterator = list.iterator();

//          while(iterator.hasNext()) {
//              String fruit = iterator.next();
//              System.out.println(fruit);
//          }
           
        
//     }
// }

// class MyThread extends Thread {
//     public void run() {
//         for (int i = 1; i <= 5; i++) {
//             System.out.println(i + " from " + Thread.currentThread().getName());
//         }
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         MyThread t1 = new MyThread();
//         MyThread t2 = new MyThread();
//         t1.start(); // starts thread
//         t2.start();
//     }
// }


// class Multi extends Thread {
//     public void run() {
//         System.out.println("Running: " + Thread.currentThread().getName());
//     }

//     public static void main(String[] args) {
//         Multi t1 = new Multi();
//         Multi t2 = new Multi();
//         t1.start();
//         t2.start();
//     }
// }

class CountingThread extends Thread {
        String name;

        CountingThread(String name) {
                this.name = name;
        }

        public void run() {
                for (int i = 1; i <= 3; i++) {
                        System.out.println(name + ": " + i);
                        try {
                                Thread.sleep(1000); // Sleep 1 second
                        } catch (InterruptedException e) {
                                System.out.println(name + " interrupted");
                        }
                }
        }

        public static void main(String[] args) {
                CountingThread t1 = new CountingThread("Thread A");
                CountingThread t2 = new CountingThread("Thread B");
                t1.start();
                t2.start();
        }
}
    