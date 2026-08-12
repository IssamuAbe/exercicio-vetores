import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Escolha o tamanho do vetor: ");
        int tamanho = sc.nextInt();
        int[] vetor = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            System.out.println("Digite o valor " + (i + 1) + " do vetor: ");
            vetor[i] = sc.nextInt();
        }

        ordenaVetorCrescente(vetor);
        ordenaVetorDecrescente(vetor);

        sc.nextLine();
        System.out.println("Obrigado por usar nosso sistema! Qual é o seu nome?");
        String nome = sc.nextLine();
        numeroVogais(nome);
        sc.close();

    }

    private static void ordenaVetorCrescente(int[] vetor) {
        System.out.println("O vetor ordenado de maneira crescente é: ");
        for (int i = 0; i < vetor.length; i++) {
            for (int j = i; j < vetor.length; j++) {
                if (vetor[j] < vetor[i]) {
                    int aux = vetor[i];
                    vetor[i] = vetor[j];
                    vetor[j] = aux;
                }

            }
        }
        exibirVetor(vetor);
    }

    private static void ordenaVetorDecrescente(int[] vetor) {
        System.out.println("O vetor ordenado de maneira decrescente é: ");
        for (int i = 0; i < vetor.length; i++) {
            for (int j = i; j < vetor.length; j++) {
                if (vetor[j] > vetor[i]) {
                    int aux = vetor[i];
                    vetor[i] = vetor[j];
                    vetor[j] = aux;
                }

            }
        }
        exibirVetor(vetor);
    }

    public static void exibirVetor(int[] vetor){
        for(int i = 0; i < vetor.length; i++){
            System.out.println(vetor[i]);
        }
    }

    public static void numeroVogais(String nome){
        int vogais = 0;
        for(int i = 0; i < nome.length(); i++){
            char letra = nome.charAt(i);
            if ("aeiouAEIOU".indexOf(letra) != -1){
                vogais++;
            }

        }
        System.out.println(nome + ", seu nome possui " + vogais + " vogais.\nAté logo!");
    }
}