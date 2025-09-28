package gestionTableaux;

public class Tableau {

	private int N;
	private int [] tab;

	public int[] getTab() {
		return tab;
	}

	public void setTab(int[] tab) {
		this.tab = tab;
	}

	public Tableau(int n) {
		super();
		N = n;
		tab=new int[n];
	}

	public int getN() {
		return N;
	}

	public void setN(int n) {
		N = n;
	}
	
	
	public void affiche() {
		for (int i=0;i<N; i++) {
			System.out.print(tab[i]);
		}
	}
	
	public int moyenne() {
		int s=0;
		int nbre=0;
		for(int i =0;i<N;i++) {
			if(tab[i]>200) {
				s+=tab[i];
				nbre++;
			}
		}
		int m = s/nbre;
		return m;		
	}
	
	public void max() {
		if (N==0) {
			System.out.println("tableau vide");
		}
		else if(N==1) {
			System.out.println("le rang du plus grand element est " + 0 + " et sa valeur est " + tab[0]);
		}else {
			int max = tab[0];
			int index = 0;
			for(int i=1;i<N;i++) {
				if (tab[i] > max)
					max = tab[i];
					index = i;
			}
			System.out.println("le rang du plus grand element est " + 0 + " et sa valeur est " + tab[0]);
		}
	}
}
