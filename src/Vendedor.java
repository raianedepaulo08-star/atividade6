public class Vendedor extends Funcionario{
    private double totalVendas;

    public Vendedor(String nome, String cpf, double salarioBase, double totalVendas){
        super(nome, cpf, salarioBase);
        this.totalVendas = totalVendas;
    }

    @Override
    public double calcularSalario(){
        return salarioBase + totalVendas * 0.05;
    }

}
