public class Gerente extends Funcionario {

    public Gerente(String nome, String cpf, double salariobase){
        super(nome,cpf,salariobase);
    }
    @Override
    public double calcularSalario(){
        return salarioBase + salarioBase *0.2;
    }
}
