package gestionTableaux;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Tableau tb = new Tableau(5);
		int [] t = {5,3,4,6,8};
		tb.setTab(t);
		tb.affiche();
		
		/*
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Veuillez saisir la taille d'un tableau");
		int n = sc.nextInt();
		int tab[] = new int[n];
		
		for(int i=0; i<n;i++) {
			System.out.println("Veuillez saisir l'élément" + i);
			tab[i] = sc.nextInt();
		}
		
		System.out.print("le tableau saisi est tab = ");
		for(int i=0; i<n;i++) {
			System.out.print(tab[i] + " ");
		}
		System.out.println();
		
		String c;
		do {
			System.out.println("Veuillez saisir l'operation à effectuer");
			c = sc.next();
			
			if (c == "s") {
				System.out.println("Veuillez saisir la position de l'élément à supprimer");
				int pos = sc.nextInt();
				System.out.println("veuillez saisir l'élément à supprimer");
				int elt = sc.nextInt();
				
				for(int i= pos;i<n;i++) {
					tab[i]=tab[i+1];
				}
				n--;
			}
		}
		while (c!="q");
		
		System.out.print("le tableau après suppression est tab = ");
		for(int i=0; i<n;i++) {
			System.out.print(tab[i] + " ");
		}
		System.out.println();
		
		System.out.print("le tableau avant tri est tab = ");
		for(int i=0; i<n;i++) {
			System.out.print(tab[i] + " ");
		}
		System.out.println();
		int somme = 0;
		for(int i=0;i<n;i++) {
			somme+=tab[i];
		}
		//System.out.println("la somme des éléments du tableau saisi est "  + somme);
		
		System.out.print("le tableau après tri est tab = ");
		
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if (tab[i]>tab[j]) {
					int x = tab[i];
					tab[i] = tab[j];
					tab[j]=x;
				}
			}
		}
		for(int i=0; i<n;i++) {
			System.out.print(tab[i] + " ");
		}
		System.out.println();
	*/}
}
