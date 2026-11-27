
import java.util.Scanner;

public class controleestoque {

    public static void main(String[] args) {

        System.out.println("Estoque de produtos");

        // Menu principal do sistema
        System.out.println("=========STOCKMANAGER=========");
        System.out.println("1 - Consultar estoque");
        System.out.println("2 - Entrada de produtos");
        System.out.println("3 - Retirada de produtos");
        System.out.println("4 - Cadastrar produtos");
        System.out.println("5 - Sair");

        // Recebe informações do usuário
        Scanner entrada = new Scanner(System.in);

        // Produtos cadastrados no estoque
        String produto = "mouses";
        int quantidade = 10;

        String produto2 = "teclados";
        int quantidade2 = 2;

        String produto3 = "Placa de video";
        int quantidade3 = 1;

        String produto4 = "placa mae";
        int quantidade4 = 0;

        System.out.println("Digite a opção desejada:");
        int opcao = entrada.nextInt();

        // OPÇÃO 1 - CONSULTAR ESTOQUE
        if (opcao == 1) {
            System.out.println("escolheu consultar estoque");

            // Submenu de produtos
            System.out.println("1 - Mouses");
            System.out.println("2 - Teclados");
            System.out.println("3 - Placas de video");
            System.out.println("4 - Placas mae");
            System.out.println("Selecione o produto:");

            int escolhaProduto = entrada.nextInt();

            // Verifica qual produto deseja consultar
            if (escolhaProduto == 1) {
                System.out.println(produto + ": " + quantidade + " unidades");

            } else if (escolhaProduto == 2) {
                System.out.println(produto2 + ": " + quantidade2 + " unidades");

            } else if (escolhaProduto == 3) {
                System.out.println(produto3 + ": " + quantidade3 + " unidades");

            } else if (escolhaProduto == 4) {
                System.out.println(produto4 + ": " + quantidade4 + " unidades");

            } else {
                System.out.println("Produto invalido");
            }

        // OPÇÃO 2 - ENTRADA DE PRODUTOS
        } else if (opcao == 2) {
            System.out.println("escolheu entrada de produtos");

        // OPÇÃO 3 - RETIRADA DE PRODUTOS
        } else if (opcao == 3) {

            System.out.println("escolheu retirada de produtos");

            // Submenu de produtos
            System.out.println("1 - Mouses");
            System.out.println("2 - Teclados");
            System.out.println("3 - Placas de video");
            System.out.println("4 - Placas mae");
            System.out.println("Selecione o produto:");

            int escolhaProduto = entrada.nextInt();

            // Retirada de mouses
            if (escolhaProduto == 1) {

                System.out.println("Quantos mouses deseja retirar?");
                int vendidos = entrada.nextInt();

                if (vendidos <= 0) {
                    System.out.println("Quantidade invalida");
                } else if (vendidos > quantidade) {
                    System.out.println("Retirada nao permitida");
                } else {
                    quantidade -= vendidos;
                    System.out.println("Retirada realizada com sucesso");
                }

            // Retirada de teclados
            } else if (escolhaProduto == 2) {

                System.out.println("Quantos teclados deseja retirar?");
                int vendidos2 = entrada.nextInt();

                if (vendidos2 <= 0) {
                    System.out.println("Quantidade invalida");
                } else if (vendidos2 > quantidade2) {
                    System.out.println("Retirada nao permitida");
                } else {
                    quantidade2 -= vendidos2;
                    System.out.println("Retirada realizada com sucesso");
                }

            // Retirada de placas de video
            } else if (escolhaProduto == 3) {

                System.out.println("Quantas placas de video deseja retirar?");
                int vendidos3 = entrada.nextInt();

                if (vendidos3 <= 0) {
                    System.out.println("Quantidade invalida");
                } else if (vendidos3 > quantidade3) {
                    System.out.println("Retirada nao permitida");
                } else {
                    quantidade3 -= vendidos3;
                    System.out.println("Retirada realizada com sucesso");
                }

            // Retirada de placas mae
            } else if (escolhaProduto == 4) {

                System.out.println("Quantas placas mae deseja retirar?");
                int vendidos4 = entrada.nextInt();

                if (vendidos4 <= 0) {
                    System.out.println("Quantidade invalida");
                } else if (vendidos4 > quantidade4) {
                    System.out.println("Retirada nao permitida");
                } else {
                    quantidade4 -= vendidos4;
                    System.out.println("Retirada realizada com sucesso");
                }

            } else {
                System.out.println("Produto invalido");
            }

            // Verifica a situação do estoque após a retirada
            if (quantidade == 0) {
                System.out.println("produto esgotado");
            } else if (quantidade <= 3) {
                System.out.println("mouses estoque baixo, realize pedido!");
            } else {
                System.out.println("mouse estoque normal");
            }

            if (quantidade2 == 0) {
                System.out.println("produto esgotado");
            } else if (quantidade2 <= 3) {
                System.out.println("teclado estoque baixo, realize pedido!");
            } else {
                System.out.println("teclado estoque normal");
            }

            if (quantidade3 == 0) {
                System.out.println("produto esgotado");
            } else if (quantidade3 <= 3) {
                System.out.println("Placa de video estoque baixo, realize pedido");
            } else {
                System.out.println("Placa de video estoque normal");
            }

            if (quantidade4 == 0) {
                System.out.println("produto esgotado");
            } else if (quantidade4 <= 3) {
                System.out.println("placa mae estoque baixo, realize pedido");
            } else {
                System.out.println("placa mae estoque normal");
            }

            // Exibe as quantidades atualizadas
            System.out.println(produto + ": " + quantidade + " unidades");
            System.out.println(produto2 + ": " + quantidade2 + " unidades");
            System.out.println(produto3 + ": " + quantidade3 + " unidades");
            System.out.println(produto4 + ": " + quantidade4 + " unidades");

        // OPÇÃO 4 - CADASTRAR PRODUTOS
        } else if (opcao == 4) {
            System.out.println("Escolheu cadastrar produtos");

        // OPÇÃO 5 - SAIR
        } else if (opcao == 5) {
            System.out.println("Sair");

        } else {
            System.out.println("opcao invalida");
        }

    }
}
