import java.util.Scanner;

public class Caixa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Saldo inicial definido pelo enunciado
        double saldo = 500.00;
        int opcao;

        // Utilizamos o do-while porque o menu deve ser exibido pelo menos uma vez
        do {
            System.out.println("\n=== CAIXA ELETRÔNICO ===");
            System.out.println("1 - Consultar Saldo");
            System.out.println("2 - Realizar Depósito");
            System.out.println("3 - Realizar Saque");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            // Estrutura switch para lidar com as múltiplas escolhas do menu
            switch (opcao) {
                case 1:
                    // Formatação de saída para exibir duas casas decimais
                    System.out.printf("Seu saldo atual é: R$ %.2f\n", saldo);
                    break;

                case 2:
                    System.out.print("Digite o valor para depósito: R$ ");
                    double valorDeposito = scanner.nextDouble();

                    if (valorDeposito > 0) {
                        saldo += valorDeposito; // Uso do operador de atribuição +=
                        System.out.println("Depósito realizado com sucesso!");
                    } else {
                        System.out.println("Valor inválido! O depósito deve ser maior que zero.");
                    }
                    break;

                case 3:
                    System.out.print("Digite o valor para saque: R$ ");
                    double valorSaque = scanner.nextDouble();

                    if (valorSaque <= 0) {
                        System.out.println("Valor inválido! O saque deve ser maior que zero.");
                    } else if (valorSaque > saldo) {
                        System.out.println("Saldo insuficiente! Seu saldo atual é R$ " + saldo);
                    } else {
                        saldo -= valorSaque; // Uso do operador de atribuição -=
                        System.out.println("Saque realizado com sucesso!");
                    }
                    break;

                case 4:
                    System.out.println("Encerrando o sistema. Obrigado por utilizar nosso caixa eletrônico!");
                    break;

                default:
                    // Captura qualquer número que não seja 1, 2, 3 ou 4
                    System.out.println("Opção inválida! Por favor, tente novamente.");
                    break;
            }

        } while (opcao != 4); // O laço continua até o usuário escolher a opção 4

        scanner.close();
    }
}