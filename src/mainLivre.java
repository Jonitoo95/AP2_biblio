import java.util.Scanner;

public class mainLivre {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner masaisie = new Scanner(System.in);
		String titre,auteur;
		Float prix;
		Livre l1,l2;
		
		System.out.println("Donner le titre : ");
		titre = masaisie.nextLine();
		System.out.println("Donner l'auteur : ");
		auteur = masaisie.nextLine();
		System.out.println("Donner le prix : ");
		prix = masaisie.nextFloat();
		
		//bug scanner apres un nextfloat il faut refaire une saisie dans le vide
		masaisie.nextLine();
		
		l1 = new Livre(titre, auteur, prix);
		
		System.out.println("Donner le titre : ");
		titre = masaisie.nextLine();
		System.out.println("Donner l'auteur : ");
		auteur = masaisie.nextLine();
		System.out.println("Donner le prix : ");
		prix = masaisie.nextFloat();
		
		l2 = new Livre(titre, auteur, prix);
		
		l1.afficher();
		l2.afficher();
				

	}

}
