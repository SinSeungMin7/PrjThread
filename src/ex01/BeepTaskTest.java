package ex01;

import java.awt.Toolkit;

public class BeepTaskTest {

	public static void main(String[] args) throws InterruptedException {
		
		for (int i = 0; i < 5; i++) {
			// 다음 "탕" 실행까지 0.5초 기다림
			try { // Surround 선택 시
				System.out.println("탕");
			//	throw new InterruptedException("메롱");
				Thread.sleep(500);// 0.5초 대기, 1000 = 1초 
			} catch (InterruptedException e) { // 에러메시지 출력
				e.printStackTrace();
			}  
		}
		
		Toolkit toolkit = Toolkit.getDefaultToolkit();
		for (int i = 0; i < 5; i++) {
			toolkit.beep();
			Thread.sleep(500); // 0.5 초 대기 후 출력
		}
		
	}

}
