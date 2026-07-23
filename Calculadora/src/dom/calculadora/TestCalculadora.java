package dom.calculadora;

public class TestCalculadora {

	public static final String RESET = "\u001B[0m";
	public static final String VERDE = "\u001B[32m";
	public static final String AZUL = "\u001B[34m";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculadora respuestas = new Calculadora();
		int sum = respuestas.sumar(5, 6);
		System.out.println(VERDE + "El resulado de la suma es: " + sum + RESET);

		int res = respuestas.restar(6, 2);
		System.out.println(AZUL + "El resultado de la resta es: " + res + RESET);

		double mul = respuestas.multiplicar(6, 2);
		System.out.println(VERDE + "El resultado de la multiplicacion es: " + mul + RESET);

		double div = respuestas.dividir(6, 2);
		System.out.println(AZUL + "El resultado de la divicion es: " + div + RESET);

		double prom = respuestas.promedio(6, 2, 4);
		System.out.println(VERDE + "El promedio es: " + prom + RESET);

		respuestas.mostrarResultado();

	}

}
