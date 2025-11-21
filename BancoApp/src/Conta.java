public abstract class Conta {
    private int numero;
    private String titular;
    protected double saldo;

    public Conta(int numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Não é possível depositar valor negativo ou zero.");
            return;
        }
        saldo += valor;
    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return;
        }
        if (saldo < valor) {
            throw new SaldoInsuficienteException("Saldo insuficiente para saque.");
        }
        saldo -= valor;
    }

    public double getSaldo() { return saldo; }
    public int getNumero() { return numero; }
    public String getTitular() { return titular; }

    public abstract void atualizarSaldo();
}
