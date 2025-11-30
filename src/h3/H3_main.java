package h3;

public class H3_main {
	public static void main(String[] args) {
		// lücken?
		//WENN das gleiche array zweimal eingegeben wird?? dann soll es true sein
		//wenn die arrays leer sind sollte dann true rauskommen?? bisher ist false!!!!!!
		//MUSS DIE METHODE IN DEN KONSTRUKTOR
		//HINWEISE BEACHTEN

		int[] a = {1};
		int[] b = {1};
		compareArraysVal(a,b);
		
	}

	public static boolean compareArraysVal(int[] a,int[] b) {
		
		
		if(a==null && b==null) {  //so einen null check
			return true;
		}
		if(a==null) {
			return false;
		}
		if(b==null) {
			return false;
		}
		
		if(a.length ==0 && b.length==0) {        // null ist nicht gleich {} da muss man aufpassen
			return true;           //zb dieser if test muss nach dem null.abfragen stehen weil hier ja wieder .length steht!
		}
		
		
		
		
		
		int x=0;
		int y=0;
		int z=0;
		boolean rueckgabe = false;
		if(a.length==b.length) {
		for(int i=0;i<a.length;i++) {
			
			for(int j=0;j<a.length;j++) {
				if(a[i]==a[j]) {
					z++;
				}
			}
				for(int k=0;k<a.length;k++) {
					if(a[i]==b[k]) {
						x++;
					}
				}
			if(z==x){
				y++;
			}
			if(y==a.length) {
				rueckgabe = true;
			}
				
				
		}
		}else {
			rueckgabe = false;
		}
		
	return rueckgabe;
	}
}
