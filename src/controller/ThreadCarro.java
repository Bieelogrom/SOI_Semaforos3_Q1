package controller;

import java.util.concurrent.Semaphore;

public class ThreadCarro extends Thread {
	
	private int idCarro;
	private static String[] sentido = {"Vermelho", "Azul", "Amarelo", "Verde"};
	private static Semaphore semaforo = new Semaphore(1);
	
	public ThreadCarro(int idCarro) {
		this.idCarro = idCarro;
	}
	
	@Override
	public void run() {
		try {
			semaforo.acquire();
			passarCarro();
		}catch(Exception e) {
			String msg = e.getMessage();
			System.err.println(msg);
		}finally {
			semaforo.release();
		}
	}

	private void passarCarro() throws Exception {
		System.out.println("O carro "+threadId()+" está passando pelo sentido "+sentido[idCarro]+".");
		Thread.sleep(5000);
	}
}
