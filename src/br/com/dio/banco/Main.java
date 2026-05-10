package br.com.dio.banco;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        Banco banco = new Banco("Banco Digital DIO");

        Cliente clienteLucas = new Cliente("Lucas");
        Cliente clienteAna = new Cliente("Ana");

        Conta contaCorrente = new ContaCorrente(clienteLucas);
        Conta contaPoupanca = new ContaPoupanca(clienteAna);

        banco.adicionarConta(contaCorrente);
        banco.adicionarConta(contaPoupanca);

        contaCorrente.depositar(new BigDecimal("250.00"));
        contaCorrente.transferir(new BigDecimal("80.00"), contaPoupanca);
        contaPoupanca.sacar(new BigDecimal("30.00"));

        banco.listarContas();
        System.out.println();

        contaCorrente.imprimirExtrato();
        System.out.println();
        contaPoupanca.imprimirExtrato();
    }
}
