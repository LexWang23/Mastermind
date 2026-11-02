package master1;

import java.util.Scanner;
import java.util.random.RandomGenerator;

class MastermindSpel {

	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);

//	pin kleuren
		String[] kleuren = new String[6];
		kleuren[0] = "rood";
		kleuren[1] = "oranje";
		kleuren[2] = "geel";
		kleuren[3] = "groen";
		kleuren[4] = "blauw";
		kleuren[5] = "paars";

		String[] checken = new String[3];
		checken[0] = "zwart";
		checken[1] = "wit";
		checken[2] = "leeg";

		int zwartePinnen = 0;
		int wittePinnen = 0;

		//wincondition
		boolean gewonnen = false;

//		geheimecode maken
		String[] geheimeCodes = new String[4];
		geheimeCodes[0] = kleuren[0];
		geheimeCodes[1] = kleuren[1];
		geheimeCodes[2] = kleuren[2];
		geheimeCodes[3] = kleuren[3];

//		pogingen
		String[] poging = new String[4];

		for (int rij = 1; rij <= 10; rij++) {

			System.out.println("speler 1: codemaker");
			System.out.println("speler 2: codekraker");

			
			System.out.println("vakje1");
			poging[0] = input.nextLine();

			System.out.println("vakje2");
			poging[1] = input.nextLine();

			System.out.println("vakje3");
			poging[2] = input.nextLine();

			System.out.println("vakje4");
			poging[3] = input.nextLine();

//			System.out.println("de code is:");
//			System.out.println(geheimeCodes[0] + " " + geheimeCodes[1] + " " + geheimeCodes[2] + " " + geheimeCodes[3]);

			System.out.println(poging[0] + " " + poging[1] + " " + poging[2] + " " + poging[3]);

			zwartePinnen = 0;
			wittePinnen = 0;

			for (int i = 0; i < 4; i++) {

				if (poging[i].equalsIgnoreCase(geheimeCodes[i])) {
					zwartePinnen++;
				} else if (poging[i].equalsIgnoreCase(geheimeCodes[0]) || poging[i].equalsIgnoreCase(geheimeCodes[1])
						|| poging[i].equalsIgnoreCase(geheimeCodes[2]) || poging[i].equalsIgnoreCase(geheimeCodes[3])) {
					wittePinnen++;
				}
			}
			System.out.println("totale zwarte pinnen: " + zwartePinnen);
			System.out.println("totale witte pinnen: " + wittePinnen);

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
