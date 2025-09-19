import java.util.List;

public class Banco{


   private List <Conta> Contas;
   private String nome;


   public List<Conta> getContas() {
    return Contas;
    }
   public void setContas(List<Conta> contas) {
    Contas = contas;
    }
   

   public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void ListarClientes() {
        for(Conta conta : Contas) {
            System.out.println(String.format("Titular: %s", conta.cliente.getNome()));
            System.out.println(String.format("Agencia: %d", conta.getAgencia()));
            System.out.println(String.format("Numero: %d", conta.getNumero()));
            System.out.println(String.format("Saldo: %.2f", conta.getSaldo()));
            System.out.println("--------------------------------------------------");
        }
    }
    

}
