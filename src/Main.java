public class Main {

    public static void main(String[] args){
        Estagiario estagiario = new Estagiario("Ana","12345678900",150);
        System.out.println(estagiario.nome);
        System.out.println(estagiario.cpf);
        System.out.println(estagiario.salarioBase);
        System.out.println(estagiario.calcularSalario());
        Gerente gerente = new Gerente("João","1478956200",10000);
        System.out.println(gerente.nome);
        System.out.println(gerente.salarioBase);
        System.out.println(gerente.salarioBase);
        System.out.println(gerente.calcularSalario());
        Vendedor vendedor = new Vendedor("Gustavo","234567", 9000, 2000);
        System.out.println(vendedor.nome);
        System.out.println(vendedor.cpf);
        System.out.println(vendedor.salarioBase);
        System.out.println(vendedor.calcularSalario());



    }
}
