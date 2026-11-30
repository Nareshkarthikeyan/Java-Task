package stringtask;

		public class DeadlockDemo {
		    // 2 Shared Resources
		    static Object resource1 = new Object();
		    static Object resource2 = new Object();

		    public static void main(String[] args) {

		        // Thread 1 - First resource1, aprom resource2
		        Thread t1 = new Thread(() -> {
		            synchronized (resource1) {
		                System.out.println("Thread 1: Resource 1 ah lock panniten");
		                try { Thread.sleep(100); } catch (Exception e) {}
		                synchronized (resource2) {
		                    System.out.println("Thread 1: Resource 2 ah lock panniten");
		                }
		            }
		        });

		        // Thread 2 - First resource2, aprom resource1 (Reverse Order)
		        Thread t2 = new Thread(() -> {
		            synchronized (resource2) {
		                System.out.println("Thread 2: Resource 2 ah lock panniten");
		                try { Thread.sleep(100); } catch (Exception e) {}
		                synchronized (resource1) {
		                    System.out.println("Thread 2: Resource 1 ah lock panniten");
		                }
		            }
		        });

		        t1.start();
		        t2.start();

		        System.out.println("Deadlock aachu! Rendum thread um orutharukkoruthar kaathukitu irukanga!");
		
	}

}
