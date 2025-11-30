package h1;

public class H1_main {
	public static void main(String[] args) {
		int[] a = {1};
		int[] b = {1};
		isMirrorArray(a,b);
	}
	
	//wenn die arrays leer sind sollte dann true rauskommen?? bisher ist false!!!!!!
	public static boolean isMirrorArray(int[] a,int[] b){
		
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
			return true;
		}
		
		int z=0;
		boolean rueckgabe = false;
		if(a.length==b.length) {       //aufpassen weil wenn a oder b leer sind dann wird hier a.length berechnet was zu einem fehler führt?
		for(int i=0; i<a.length;i++) {
			
			if(a[i]==b[a.length-1-i]) {
				z++;
			}
			if(z==a.length) {
				rueckgabe = true;
			}else {
				rueckgabe = false;
			}
		}
			
		}else {
			rueckgabe = false;
		}
		
		return rueckgabe;
	}
	
}
