package tp3;
import java.util.Scanner;
public class test {

	public static void main(String[] args) {
		MaDate d1=new MaDate(25,07,2005);
		MaDate d2=new MaDate(2015);
		MaDate d3=new MaDate(9,12,2019);
		System.out.println(d1);
		System.out.println(d2);
		System.out.println(d3);
		System.out.println(d1.getJour());
		System.out.println(d1.getMois());
		System.out.println(d1.getAnnee());
		d2.setJours(28);
		d2.setMois(9);
		System.out.println(d2.getJour());
		System.out.println(d2.getMois());
		/*d1.ajouterUnJour();
		d3.ajouterUnJour();
		d2.ajouterPluseursJours(8);
		System.out.println(d1);
		System.out.println(d2);
		System.out.println(d3);
		d1.ajoutrUnmois();
		System.out.println(d1);
		d3.ajouterUnAn();
		System.out.println(d3);*/
		System.out.println("précisez votre choix");
		Scanner s=new Scanner(System.in);
		int a =s.nextInt();
		while(a!=1 && a!=2 && a!=3 && a!=4) {
			System.out.println("choix invalide");
			a =s.nextInt();
		}
		if(a==1) {
			System.out.println(d1);
			d1.ajouterUnJour();
			System.out.println(d1);
		}
		else if(a==2) {
			System.out.println(d2);
			d2.ajouterPluseursJours(3);
			System.out.println(d2);
		}
		else if(a==3) {
			System.out.println(d1);
			d1.ajoutrUnmois();
			System.out.println(d1);
		}
		else {
			System.out.println(d3);
			d3.ajouterUnAn();
			System.out.println(d3);
		}
		s.close();
	}

}
