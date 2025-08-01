// Nathan CLAEYS, Emmanuelle SOJKA, Antoine CHEUCLE

package ecluse;

public class Ecluse implements Runnable {
	boolean isAvailable;

	public Ecluse() {
		this.isAvailable = true;
	}

	synchronized void arrive() throws InterruptedException {
		while (!this.isAvailable)
			// Vérou de l'écluse
			wait();
		this.isAvailable = false;
		notifyAll();
	}

	synchronized void depart() throws InterruptedException {
		this.isAvailable = true;
			// Libération du vérou
		notifyAll();
	}

	@Override
	public void run() {
		// Programme principal

	}

}
