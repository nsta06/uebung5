
package h3;

import java.util.Arrays;

public class H3_main {

	public static void main(String[] args) {
		
		int input = 6279;
		int[][] einheiten = {
	            {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
	            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
	        };
        
		for (int i = 0; i < einheiten[0].length; i++) {
            
            int wert = einheiten[0][i];
            int anzahl = input / wert; 
            einheiten[1][i] = anzahl; 
            input = input % wert; 
        }
        
		System.out.println("Geldwerte (Cent): " + Arrays.toString(einheiten[0]));
        System.out.println("Benötigte Stückzahlen: " + Arrays.toString(einheiten[1]));
    }
}