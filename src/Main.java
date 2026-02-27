
public class Main{
    static void main() {
        ContaBancaria marcio = new ContaBancaria("marcio", 9878,0);
        marcio.depositar(10);
        marcio.sacar(2);


        ContaBancaria igor = new ContaBancaria("igor", 9654,300);
        igor.transferir(marcio,200);
        System.out.println(igor.verExtrato());
        System.out.println(igor.verSaldo());
        System.out.println(marcio.verSaldo());
        System.out.println(marcio.verExtrato());

    }
}