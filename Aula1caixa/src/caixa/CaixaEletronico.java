package caixa;

public class CaixaEletronico {

    private Conta conta;

    public CaixaEletronico(Conta conta) {
        this.conta = conta;
    }

    public void consultarSaldo() {
        System.out.println("Titular: " + conta.getTitular().getNome());
        System.out.println("CPF: " + conta.getTitular().getCpf());
        System.out.println("Saldo atual: R$ " + conta.getSaldo());
    }

    public void realizarDeposito(double valor) {
        conta.depositar(valor);
    }

    public void realizarSaque(double valor) {
        conta.sacar(valor);
    }
}
