package ex01;

import java.awt.Toolkit;

// Thread 는 Run 함수가 필요하다
class ShowTask implements Runnable{// 함수명을 통일하기 위해

	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.println("탕");
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
		
	} 
	
}
class BeepTask implements Runnable{

	@Override
	public void run() {
		Toolkit toolkit = Toolkit.getDefaultToolkit();
		for (int i = 0; i < 5; i++) {
			toolkit.beep();
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}
		
	}
	
}

public class BeepTaskThread {

	public static void main(String[] args) {
		
		Runnable task1 = new ShowTask();
		Thread thread1 = new Thread( task1 );
		thread1.start(  );
		
		Runnable task2 = new BeepTask();
		Thread thread2 = new Thread( task2 );
		thread2.start(  );

	}

}
