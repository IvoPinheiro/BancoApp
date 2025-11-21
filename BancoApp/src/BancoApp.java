public class BancoApp {
    public static void main(String[] args) {

        ContaCorrente cc = new ContaCorrente(1, "Ivo Pinheiro", 1000);
        ContaPoupanca cp = new ContaPoupanca(2, "Maria Silva", 500);

        System.out.println("=== Operações Iniciais ===");

        cc.depositar(300);
        cp.depositar(200);

        try {
            cc.sacar(100);
            cp.sacar(50);
            cc.transferir(cp, 200);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        cc.atualizarSaldo();
        cp.atualizarSaldo();

        System.out.println("\n=== Extratos Atualizados ===");
        cc.imprimirExtrato();
        cp.imprimirExtrato();
    }
}