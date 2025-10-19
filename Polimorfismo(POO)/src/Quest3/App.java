package Quest3;

public class App {
    public static void main(String[] args) {
        Funcionario desenvolvedor = new Desenvolvedor(5000.0);
        Funcionario suporte = new Suporte(4000.0);

        System.out.println("Salário final do Desenvolvedor: " + desenvolvedor.calcularSalarioFinal());
        System.out.println("Salário final do Suporte: " + suporte.calcularSalarioFinal());
    }
}
