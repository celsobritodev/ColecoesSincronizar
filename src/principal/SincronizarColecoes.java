package principal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


// https://youtu.be/9TtULlGYG6U?list=PLuYctAHjg89YNXAXhgUt6ogMyPphlTVQG

public class SincronizarColecoes {
	
	private static List<String> lista = new ArrayList<>();

	public static void main(String[] args) throws InterruptedException {
		lista = Collections.synchronizedList(lista);
		
		MeuRunnable runnable = new MeuRunnable();
		Thread t0 = new Thread(runnable);
		Thread t1 = new Thread(runnable);
		Thread t2 = new Thread(runnable);
		t0.start();
		t1.start();
		t2.start();
		Thread.sleep(250);
		System.out.println(lista);
	}
	
	
	public static class MeuRunnable implements Runnable {

		@Override
		public void run() {
			lista.add("Inscreva-se no canal! ");
			String name = Thread.currentThread().getName();
			System.out.println(name + " adicionou um item à lista.");
		}

	}

}
