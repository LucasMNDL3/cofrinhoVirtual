
import java.util.ArrayList;
import java.util.Scanner;

public class CofrinhoVirtual {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<Double> movimentacoes = new ArrayList<>(); //Lista vazia
        int opcao = 0;

        System.out.println("===Cofrinho Virtual ===");

        //Loop principal - vai rodar até opcao = 3

        while (opcao != 3) {

            // Menu

            System.out.println("\n1 - Adicionar dinheiro");
            System.out.println("2 - Ver total");
            System.out.println("3 - Sair \n");
            System.out.println("Escolha: ");
            opcao = teclado.nextInt();

            if (opcao == 1) {
                System.out.println("Quanto R$? ");
                double valor = teclado.nextDouble();
                movimentacoes.add(valor); // Adiona no final da lista
                System.out.println("Adicionado! Total de itens: " + movimentacoes.size());
            } else if (opcao == 2) {
                double soma = 0; //For each: para cada valor dentro da lista.
                for (double valorAtual : movimentacoes) {
                    soma = soma + valorAtual;
                }
                System.out.printf("Total no cofre: R$ %.2f\n", soma);
                System.out.println("Quantas vezes guardou: " + movimentacoes.size());
            } else if (opcao == 3) {
                System.out.println("Cofre trancado com sucesso.");
            } else System.out.println("Opção inválida, tente uma das opções acima: 1, 2 ou 3.");
        }
        teclado.close();
    }
}
