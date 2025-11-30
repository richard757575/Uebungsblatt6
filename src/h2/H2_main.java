package h2;

public class H2_main {
	public static void main(String[] args) {
		int[] a = {1};
		int[] b = {1};
		compareArrays(a,b);
	}
	//aufpassen wenn a= null und oder b=null kommt es zum fehler weil a.length keine länge hat
	
	public static boolean compareArrays(int[] a,int[] b) {
		
		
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
		if(a.length==b.length) {
		for(int i =0;i<a.length;i++) {
			
			if(a[i]==b[i]) {
				z++;
			}
		}
		if(z==a.length) {
			rueckgabe = true;
		}
		}else {
			rueckgabe = false;
		}
		return rueckgabe;
	}
	
	
	
	
}
