package p2;

public class P2_main {

	public static String shortenToLowerCase(String input, int shortenBy) {
		
		if(shortenBy>=input.length()) {
		return input="" ;
		}
		else {
		
		String shortendword= input.substring(0, (input.length()-shortenBy));
		
		return shortendword.toLowerCase();
		}
	}
    public static void main(String[]args) {
       
    String input="RindfLeischetikETTierung";
    int shortenBy=2;                        //Anzahl der verkürzenden Buchstaben
    
    System.out.println(shortenToLowerCase(input, shortenBy));
	
	}
	
	
}
