package p1;

public class P1_main {
	
   public static void main(String[]args) {

   int a= 56;
	
   System.out.println(getNumber(a));
   }
	
	
 
   public static int getNumber(int a) {
	  int i= (a>42) ? 42 : 0; 
	  return i;
   }
   
}
