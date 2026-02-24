import java.util.ArrayList;
import java.util.Scanner;

class Produto {
    String nome;
    double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }
}

public class Dsf3 {

    static ArrayList<Produto> estoque = new ArrayList<>();
    static double caixa = 100.0;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Compra");
            System.out.println("2 - Venda");
            System.out.println("3 - Estoque");
            System.out.println("4 - Financeiro");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    realizarCompra(scanner);
                    break;
                case 2:
                    realizarVenda(scanner);
                    break;
                case 3:
                    mostrarEstoque();
                    break;
                case 4:
                    mostrarFinanceiro();
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    public static void realizarCompra(Scanner scanner) {
        System.out.print("Nome do produto: ");
        String nome = scanner.nextLine();

        System.out.print("Preço do produto: ");
        double preco = scanner.nextDouble();

        if (preco > caixa) {
            System.out.println("Saldo insuficiente em caixa!");
            return;
        }

        estoque.add(new Produto(nome, preco));
        caixa -= preco;

        System.out.println("Produto comprado e adicionado ao estoque.");
    }

    public static void realizarVenda(Scanner scanner) {
        System.out.print("Nome do produto para venda: ");
        String nome = scanner.nextLine();

        System.out.print("Quantidade: ");
        int quantidade = scanner.nextInt();

        int vendidos = 0;

        for (int i = 0; i < estoque.size() && vendidos < quantidade; i++) {
            if (estoque.get(i).nome.equalsIgnoreCase(nome)) {
                double valorVenda = estoque.get(i).preco * 1.05; // +5%
                caixa += valorVenda;
                estoque.remove(i);
                i--; // ajustar índice após remoção
                vendidos++;
            }
        }

        if (vendidos > 0) {
            System.out.println("Venda realizada. " + vendidos + " unidade(s) vendida(s).");
        } else {
            System.out.println("Produto não encontrado em estoque.");
        }
    }

    public static void mostrarEstoque() {
        if (estoque.isEmpty()) {
            System.out.println("Estoque vazio.");
        } else {
            System.out.println("\n=== Produtos em Estoque ===");
            for (Produto p : estoque) {
                System.out.println("Produto: " + p.nome + " | Preço: R$ " + p.preco);
            }
        }
    }

    public static void mostrarFinanceiro() {
        System.out.printf("Saldo atual em caixa: R$ %.2f%n", caixa);
    }
}