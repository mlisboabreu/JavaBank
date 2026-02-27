

class Banco {
    private String nome;

    public Banco (String nome){
        this.nome = nome;
    }
    public ContaBancaria criarContaBancaria(String titular, int numero, double saldo){
        return new ContaBancaria(titular,numero,saldo);
    }
}
