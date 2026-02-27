import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;
    private List<String> extrato = new ArrayList<>();

    public ContaBancaria(String titular, int numeroConta, double saldo){
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public void depositar(double valor){
        if (valor > 0){
            saldo += valor;
            extrato.add("usuário: " + titular + ",ação: depositar, valor: " + valor);
        }
        else {
            throw new RuntimeException("saldo insuficiente");
        }

    }

    public void sacar(double valor){
        if(valor < saldo){
            saldo -= valor;
            extrato.add("usuário: " + titular + ",ação: saque, valor: " + valor);
        }
        else {
            throw new RuntimeException("saldo insuficiente");
        }

    }

    public double verSaldo(){
        return saldo;
    }

    private void receber(double valor,String remetente){
        extrato.add("usuário: " + titular + ",ação: +transferencia, valor: " + valor + ",remetente: " + remetente);
    }

    public void transferir(ContaBancaria conta, double valor){
        if (valor < saldo){
            conta.saldo += valor;
            saldo -= valor;
            conta.receber(valor,titular);
            extrato.add("usuário: " + titular + ",ação: -transferencia, valor: " + valor + ",remetente: " + conta.titular);
        }

    }

    public List<String> verExtrato(){
        return extrato;
    }



}
