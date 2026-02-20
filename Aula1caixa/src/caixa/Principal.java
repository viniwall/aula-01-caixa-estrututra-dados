package caixa;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CRIAÇÃO DE CLIENTE ===");
        System.out.print("Informe o nome do titular: ");
        String nome = scanner.nextLine();

        System.out.print("Informe o CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Informe o saldo inicial: ");
        double saldoInicial = scanner.nextDouble();

        Pessoa pessoa = new Pessoa(nome, cpf);
        Conta conta = new Conta(pessoa, saldoInicial);
        CaixaEletronico caixa = new CaixaEletronico(conta);

        int opcao;

        do {
            System.out.println("\n=== CAIXA ELETRÔNICO ===");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    caixa.consultarSaldo();
                    break;
                case 2:
                    System.out.print("Valor do depósito: ");
                    caixa.realizarDeposito(scanner.nextDouble());
                    break;
                case 3:
                    System.out.print("Valor do saque: ");
                    caixa.realizarSaque(scanner.nextDouble());
                    break;
                case 0:
                    System.out.println("Sessão encerrada.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
