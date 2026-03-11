import java.util.Objects;

public class Conta {
    private Titular titular;
    private String agencia;
    private String banco;
    private int numero;
    private double saldo;

    public Conta(Titular titular, String agencia, String banco, int numero) {
        this.titular = titular;
        this.agencia = agencia;
        this.banco = banco;
        this.numero = numero;
        this.saldo = 0.0;
    }

    public Titular getTitular() {
        return titular;
    }

    public void setTitular(Titular novoTitular) {
        this.titular = novoTitular;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public String extrato() {
        return String.format("R$ %.2f", saldo);
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public boolean depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            return true;
        }
        return false;
    }

    public boolean transferir(double valor, Conta destino) {
        if (sacar(valor)) {
            destino.depositar(valor);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Conta %d - Titular: %s - Agência: %s - Banco: %s - Saldo: R$ %.2f", 
                numero, titular.getNomeTitular(), agencia, banco, saldo);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Conta conta = (Conta) o;
        return numero == conta.numero;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }
}
