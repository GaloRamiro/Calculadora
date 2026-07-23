package dom.calculadora;

public class TestCalculadora {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculadora respuestas = new Calculadora();
		int sum = respuestas.sumar(5, 6);
		System.out.println("El resulado de la suma es: " + sum);

		int res = respuestas.restar(6, 2);
		System.out.println("El resultado de la resta es: " + res);

		double mul = respuestas.multiplicar(6, 2);
		System.out.println("El resultado de la multiplicacion es: " + mul);

		double div = respuestas.dividir(6, 2);
		System.out.println("El resultado de la divicion es: " + div);

		double prom = respuestas.promedio(6, 2, 4);
		System.out.println("El promedio es: " + prom);
		
		respuestas.mostrarResultado();

	}

}
