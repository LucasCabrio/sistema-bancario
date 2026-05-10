package br.com.dio.banco;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Banco {

    private String nome;
    private final List<Conta> contas = new ArrayList<>();

    public Banco(String nome) {
        this.nome = nome;
    }

    public void adicionarConta(Conta conta) {
        if (conta == null) {
            throw new IllegalArgumentException("Conta deve ser informada.");
        }

        contas.add(conta);
    }

    public void listarContas() {
        System.out.println("Contas do banco " + nome + ":");
        contas.forEach(conta -> System.out.printf(
                "Agencia: %d | Numero: %d | Titular: %s%n",
                conta.getAgencia(),
                conta.getNumero(),
                conta.getCliente().getNome()
        ));
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Conta> getContas() {
        return Collections.unmodifiableList(contas);
    }
}
