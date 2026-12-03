/*
8. Crie maiorDeDois(int a, int b) retornando o maior.
*/

public class Exercicio08 {
    static int maiorDeDois(int a, int b) {
        return a >= b ? a : b;
    }

    public static void main(String[] args) {
        System.out.println(maiorDeDois(14, 29));
    }
}
