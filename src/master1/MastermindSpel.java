package master1;

import java.util.Random;
import java.util.Scanner;

class MastermindSpel {

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);
		Random randomKleuren = new Random();
		
//	pin kleuren
		String[] kleuren = { "rood", "oranje", "geel", "groen", "blauw", "paars" };

		String[] checken = { "zwart", "wit", "leeg" };

		int zwartePinnen = 0;
		int wittePinnen = 0;

		// wincondition
		boolean gewonnen = false;

//		geheimecode maken
		String[] geheimeCodes = new String[4];
		
		for (int rij = 0; rij <= 3; rij++) {
		geheimeCodes[rij] = kleuren[randomKleuren.nextInt(6)];
		}
		
		System.out.println("de code is:");
		System.out.println(geheimeCodes[0] + " " + geheimeCodes[1] + " " + geheimeCodes[2] + " " + geheimeCodes[3]);

//		pogingen
		String[] poging = new String[4];
		
		System.out.println("speler 1: codemaker");
		System.out.println("speler 2: codekraker");

		for (int rij = 1; rij <= 10; rij++) {
			
			System.out.println("poging " + rij + " van de 10");

			Helper pogingen = new Helper();
			pogingen.geefPogingen(poging);

			zwartePinnen = 0;
			wittePinnen = 0;
			
			// poging vergelijken met de code.
		Helper pogingPhecken = new Helper();
		zwartePinnen = pogingPhecken.checkPoging(geheimeCodes, poging);

			// laten zien of je hebt gewonnen of verloren.
		
			if (zwartePinnen == 4) {
				System.out.println("🎉je hebt gewonnen!!!");
				gewonnen = true;
				break;
			}
		}
		if (gewonnen == false) {
			System.out.println("je hebt verloren😭😢");
		}
		
	}
}