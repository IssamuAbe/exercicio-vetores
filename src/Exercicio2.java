import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        System.out.println("Bem vindo ao programa! Digite o tamanho do vetor.");
        Scanner sc = new Scanner(System.in);
        int tamanhoVetor = sc.nextInt();
        int[] vetor = new int[tamanhoVetor];
        for (int i = 0; i < tamanhoVetor; i++) {
            System.out.println("Digite o valor da posicao " + (i + 1) + ": ");
            vetor[i] = sc.nextInt();
        }
        System.out.println("Multiplicamos os valores em posicoes impares por eles mesmos. Os valores de posicoes pares foram multiplicados por 2.");
        exibirVetorModificado(vetor);
        sc.close();
    }

    public static void exibirVetorModificado(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            if((i+1) % 2 == 0) {
                vetor[i] *= 2;
            } else {
                vetor[i] *= vetor[i];
            }
        }
        for (int i = 0; i < vetor.length; i++) {
            System.out.println(vetor[i]);
        }
    }
}
