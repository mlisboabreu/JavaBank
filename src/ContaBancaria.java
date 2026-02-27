import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    private Map <String,Integer> extratoTitular = new HashMap<>();
    private Map <String,Integer> extratoSaldo = new HashMap<>();
    private Map <String,String> extratoRemetente = new HashMap<>();

    private List<Map> extrato = List.of();

    public ContaBancaria(String titular, int numeroConta, double saldo){
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public void depositar(double valor){
        if (valor > 0){
            saldo += valor;
        }
        throw new RuntimeException("valor insuficiente");
    }

    public void sacar(double valor){
        if(valor < saldo){
            saldo -= valor;
        }
        throw new RuntimeException("valor insuficiente");
    }

    public double verSaldo(){
        return saldo;
    }

    private void receber(double valor){
        saldo += valor;
    }

    public void transferir (ContaBancaria conta, double valor){
        if (valor < saldo){
            conta.receber(valor);
        }
        throw new RuntimeException("saldo insuficiente");
    }

    public List(String) verExtrato()

}
