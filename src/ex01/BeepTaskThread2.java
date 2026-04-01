package ex01;

public class BeepTaskThread2 {

	public static void main(String[] args) {
		
		Thread thread1 = new Thread(new Runnable() { // 익명의 인터페이스 만듦

			@Override
			public void run() {
				for (int i = 0; i < 5; i++) {
					System.out.println("탕");
					try {
						Thread.sleep(500);  // 0.5 초후
					} catch (InterruptedException e) { // 에러메시지 뜰때
						e.printStackTrace();
					}
					
				}				
			} 
			
			
		});
		thread1.start();

		Thread thread2 = new Thread( new Runnable() { // new Runnable() {} -> 익명클래스
			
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
		} );
		thread2.start();
	}

}
