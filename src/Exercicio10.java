/*
10. Crie parOuImpar(int numero) retornando 'PAR' ou 'IMPAR'.
*/

public class Exercicio10 {
    static String parOuImpar(int numero) {
        return numero % 2 == 0 ? "PAR" : "IMPAR";
    }

    public static void main(String[] args) {
        System.out.println(parOuImpar(8));
        System.out.println(parOuImpar(11));
    }
}
