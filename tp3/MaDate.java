package tp3;

public class MaDate {
	private int jours;
	private int mois;
	private int annee;
	@Override
	public String toString() {
		return (jours+"/"+mois+"/"+annee);
	}
	public int getJour() {
		return jours;
	}
	public int getMois() {
		return mois;
	}
	public int getAnnee() {
		return annee;
	}
	public void setJours(int jours) {
		this.jours=jours;
	}
	public void setMois(int mois) {
		this.mois=mois;
	}
	public void setAnnee(int annee) {
		this.annee=annee;
	}
	public MaDate(int jour,int mois,int annee) {
		jours=jour;
		this.mois=mois;
		this.annee=annee;
	}
	public MaDate(int annee) {
		this.annee=annee;
		jours=1;
		mois=1;
	}
	public void ajouterUnJour() {
		jours++;
		int n;
		switch(mois) {
		case 1: case 3: case 5: case 7: case 8: case 10: case 12:n=31;
				break;
				case 4: case 6: case 9: case 11:n=30;
				break;
				case 2:
					if(annee%4==0 && annee%100!=0 || annee%400==0) {
						n=29;
					}
					else {
						n=28;
					}
				break;
				default:
					n=0;
				break;}
		if(jours>n) {
			jours=1;
			mois++;
		}
		if(mois>12) {
			mois=1;
			annee++;}
		
	}
	public void ajouterPluseursJours(int n) {
		for(int i=0;i<n;i++) {
			ajouterUnJour();
		}
	}
	public void ajoutrUnmois(){
		if(mois==12) {
			mois=1;
			annee++;
		}
		else {
		mois++;}
	}
	public void ajouterUnAn(){
		annee++;	
	}
}
