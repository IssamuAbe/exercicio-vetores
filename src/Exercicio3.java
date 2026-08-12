import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        System.out.println("Bem-vindo! Digite seu nome e eu te mostro ele ao contrario!");
        Scanner sc = new Scanner(System.in);
        String nome = sc.nextLine();
        char[] vetorNome = nome.toCharArray();

        nomeInvertido(vetorNome);
    }
    public static void nomeInvertido(char[] vetorNome) {
        for (int i = 0; i < vetorNome.length/2; i++) {
                char aux = vetorNome[i];
                vetorNome[i] = vetorNome[vetorNome.length - 1 - i];
                vetorNome[vetorNome.length - 1 - i] = aux;
        }
        String nomeInvertido = new String(vetorNome);
        System.out.println("Seu nome invertido é " + nomeInvertido);
        }
    }

