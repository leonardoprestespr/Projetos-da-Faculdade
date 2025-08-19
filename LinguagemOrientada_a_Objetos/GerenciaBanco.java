/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.gerenciabanco;

import java.util.Scanner;

class contaBancaria {

    public String nome;
    public String sobrenome;
    public String cpf;
    public double saldo;

    public contaBancaria(String nome, String sobrenome, String cpf) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.cpf = cpf;
        this.saldo = 0.0;
    }

    public double consultarSaldo() {
        return saldo;
    }

    public void deposito(double valor) {
        saldo += valor;
        System.out.println("Depósito de R$" + valor + " Realizado com sucesso!");
    }

    public void sacar(double valor) {
        if (saldo >= valor) {
            saldo -= valor;
            System.out.printf("Saque de R$" + valor + " Realizado com sucesso!");
        } else {
            System.out.println("Saldo Insuficiente!");
        }
    }

    public void exibirMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("---- MENU ----");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Realizar depósito");
            System.out.println("3. Realizar saque");
            System.out.println("4. Encerrar");
            System.out.println("Selecione uma opção:");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Saldo disponível:");
                    System.out.println("R$:" + consultarSaldo());
                    break;
                case 2:
                    System.out.println("Informe o valor do depósito:");
                    System.out.print("R$");
                    double valorDeposito = scanner.nextDouble();
                    deposito(valorDeposito);
                    break;
                case 3:
                    System.out.println("Informe o valor do saque:");
                    System.out.print("R$");
                    double valorSaque = scanner.nextDouble();
                    sacar(valorSaque);
                    break;
                case 4:
                    System.out.println("Encerrando.......");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente!");
            }
        } while (opcao != 4);
    }
}

public class GerenciaBanco {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Seja bem vindo ao sistema bancário!");
        System.out.println("informe seu nome: ");
        String nome = scanner.nextLine();
        System.out.println("Informe seu sobrenome:");
        String sobrenome = scanner.nextLine();
        System.out.println("Informe seu CPF:");
        String cpf = scanner.nextLine();

        contaBancaria conta = new contaBancaria(nome, sobrenome, cpf);

        conta.exibirMenu();

        scanner.close();
    }
}
