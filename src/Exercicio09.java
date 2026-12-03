/*
9. Crie saudacao(String nome) retornando uma String pronta para imprimir.
*/

public class Exercicio09 {
    static String saudacao(String nome) {
        return "Olá, " + nome + "! Seja bem-vindo(a).";
    }

    public static void main(String[] args) {
        System.out.println(saudacao("Juliana"));
    }
}
