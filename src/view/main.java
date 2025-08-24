package view;
import br.edu.fateczl.mergebubble.mergeBubble;

public class main {

	public static void main(String[] args) {
		mergeBubble sort = new mergeBubble();
		
		int[] vetor1 = {74, 20, 74, 87, 81, 16, 25, 99, 44, 58};
		int[] vetor2 = {44, 43, 42, 41, 40, 39, 38};
		int[] vetor3 = {101, 102, 103, 125, 124, 123, 104, 105, 106, 122};
		
		sort.bubble(vetor1);
		sort.bubble(vetor2);
		sort.bubble(vetor3);
		
		System.out.println("Bubble sort: ");
		imprimirVetor(vetor1);
        imprimirVetor(vetor2);
        imprimirVetor(vetor3);
        
        int[] vetor1m = {74, 20, 74, 87, 81, 16, 25, 99, 44, 58};
		int[] vetor2m = {44, 43, 42, 41, 40, 39, 38};
		int[] vetor3m = {101, 102, 103, 125, 124, 123, 104, 105, 106, 122};
		
		sort.merge(vetor1m, 0, vetor1m.length -1);
		sort.merge(vetor2m, 0, vetor2m.length - 1);
		sort.merge(vetor3m, 0, vetor3m.length - 1);
		
		System.out.println("\nMerge Sort:");
        imprimirVetor(vetor1m);
        imprimirVetor(vetor2m);
        imprimirVetor(vetor3m);
	}
	
	 private static void imprimirVetor(int[] vetor) {
		 for (int i = 0; i < vetor.length; i++) {
			 System.out.print(vetor[i] + " ");
		 }
		 System.out.println();
	 }
}
