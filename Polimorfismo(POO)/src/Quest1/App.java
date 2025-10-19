package Quest1;

public class App {
    public static void main(String[] args) throws Exception {
        Calculadora calculadora = new Calculadora();

        System.out.println("Soma de dois inteiros: " + calculadora.somar(5, 9));
        System.out.println("Soma de três inteiros: " + calculadora.somar(   5, 8, 13));
        System.out.println("Soma de dois doubles: " + calculadora.somar(3.5, 11.5));
        
    }
}
