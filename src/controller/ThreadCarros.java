package controller;

import java.util.concurrent.Semaphore;

public class ThreadCarros extends Thread{
	
	private int carro;
	private static String[] direcoes = {"Norte", "Sul", "Leste", "Oeste"};
	private static Semaphore semaforo;
	
	public ThreadCarros (Semaphore semaforo) {
		this.semaforo = semaforo;
	}
	
	@Override
	public void run() {
		cruzamento();
	}

	private void cruzamento() {
		carro = (int) getId();
		String direcCarro = "Parado";
		System.out.println("Carro " + carro + " chegou ao cruzamento.");

		try {
			sleep((int) (Math.random() * 5000) + 100); 	// Tempo simulado de travessia
			semaforo.acquire();
			
			while (direcCarro == "Parado") {
				int i = (int) (Math.random() * 4) + 1;
				
				if(direcoes[i - 1] != "Parado") {
					direcCarro = direcoes[i - 1];
					direcoes[i - 1] = "Parado";
				}
			}
			
			System.out.println("Carro " + carro + " atravessou o cruzamento no sentido " + direcCarro);
			
		} catch(Exception e) {
			System.err.println(e.getMessage());
		} finally {
			semaforo.release();
		}
		
	}
	
	
	
}
