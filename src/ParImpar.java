import java.util.Random;

public class ParImpar {
    public static void main(String[] args) {
        int[] numeros = new int[15];
        Random random = new Random();

        // preenchendo o vetor com números aleatórios entre 1 e 100
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100) + 1; // Gera número entre 1 e 100
        }

        // numeros gerados
        System.out.println("Vetor com 15 números aleatórios entre 1 e 100:");
        for (int num : numeros) {
            System.out.println(num);
        }
    }
}
