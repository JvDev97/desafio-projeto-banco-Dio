
public abstract class Conta implements IConta{
    private  double saldo;
    private  int agencia;
    private   int numero;
    protected  Cliente cliente;

    protected static final int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;

    public Conta (Cliente cliente){
        this.agencia = Conta.AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
    }

    public void sacar( double valor){
        this.saldo = saldo - valor;
    }

    public void depositar(double valor){
        this.saldo = saldo + valor;
    }

    public void transferir(double valor, Conta ContaDestino){
        this.sacar(valor);
        ContaDestino.depositar(valor);
    }

    public double getSaldo() {
        return saldo;
    }
    public int getAgencia() {
        return agencia;
    }
    public int getNumero() {
        return numero;
    } 
    
    
    protected void ImprimirInformacoesConta() {
        System.out.println(String.format("Titular:   %s ", cliente.getNome()));
        System.out.println(String.format("Agencia:  %d ", this.agencia));
        System.out.println(String.format("Numero:  %d ", this.numero));
        System.out.println(String.format("Saldo: %.2f ", this.saldo));
    }
}
