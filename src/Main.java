public class Main {
    
public static void main(String[] args) {
    Cliente JV = new Cliente();
    JV.setNome("João Víctor");

    Conta cc = new ContaCorrente(JV);
    Conta Poupanca = new ContaPoupanca(JV);

    cc.depositar(100);
    cc.transferir(100, Poupanca);

    cc.imprimirExtrato();
    Poupanca.imprimirExtrato();

}

}
