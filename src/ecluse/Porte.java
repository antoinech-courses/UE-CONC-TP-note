// Nathan CLAEYS, Emmanuelle SOJKA, Antoine CHEUCLE

package ecluse;

public class Porte {
	private EtatPorte state = EtatPorte.Fermee;

	public synchronized void open() {
		if (state == EtatPorte.Fermee) {
			state = EtatPorte.Ouvert;

		}
	}

	public synchronized void ferme() {

		if (state == EtatPorte.Ouvert) {
			state = EtatPorte.Fermeture;
			//On attend que la porte se ferme...
			this.est_ferme();
		}
	}

	private void est_ferme() {
		if (state == EtatPorte.Fermeture) {
			state = EtatPorte.Fermee;

		}
	}

}