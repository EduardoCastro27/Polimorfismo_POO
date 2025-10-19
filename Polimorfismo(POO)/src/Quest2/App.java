package Quest2;

public class App {
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("Eduardo", "123.456.789-00");
        Funcionario p1 = new Programador("Livia", "987.654.321-00");
        Funcionario g1 = new Gerente("Carlos", "111.222.333-44");

        System.out.println("Salário do Funcionário: R$ " + f1.calcularSalario());
        System.out.println("Salário do Programadora: R$ " + p1.calcularSalario());
        System.out.println("Salário do Gerente: R$ " + g1.calcularSalario());

        Funcionario[] listaDePagamento = new Funcionario[3];

        listaDePagamento[0] = new Funcionario("Eduardo", "123.456.789-00"); 
        listaDePagamento[1] = new Programador("livia", "987.654.321-00");
        listaDePagamento[2] = new Gerente("Carlos", "111.222.333-44");
        
        System.out.println("\nProcessando pagamentos:");
        for (Funcionario func : listaDePagamento) {
            System.out.println("Pagando R$ " + func.calcularSalario() + " para " + func.nome);
        }
    }
}
