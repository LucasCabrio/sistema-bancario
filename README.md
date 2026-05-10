# Sistema Bancario

Desafio de Orientacao a Objetos em Java que modela um banco digital com contas corrente e poupanca.

## Conceitos aplicados

- Abstracao: classes representam entidades do dominio bancario, como `Banco`, `Cliente` e `Conta`.
- Encapsulamento: atributos privados/protegidos e acesso controlado por metodos.
- Heranca: `ContaCorrente` e `ContaPoupanca` herdam de `Conta`.
- Polimorfismo: operacoes sao definidas por `IConta` e especializadas pelas classes concretas.

## Como executar

Na pasta `sistema-bancario`, compile e execute:

```bash
javac -d out src/br/com/dio/banco/*.java
java -cp out br.com.dio.banco.Main
```
