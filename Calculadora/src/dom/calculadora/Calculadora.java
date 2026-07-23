package dom.calculadora;

public class Calculadora {

	public int sumar(int a, int b) {
		int respuesta;
		respuesta = a + b;
		return respuesta;
	}

	public int restar(int a, int b) {
		int respuesta;
		respuesta = a - b;
		return respuesta;
	}

	public double multiplicar(double a, double b) {
		double respuesta;
		respuesta = a * b;
		return respuesta;
	}

	public double dividir(double a, double b) {
		double respuesta;
		respuesta = a / b;
		return respuesta;
	}

	public double promedio(double a, double b, double c) {
		double respuesta;
		respuesta = (a + b + c) / 3;
		return respuesta;
	}
	
	public void mostrarResultado() {
		System.out.println("Ahorita no joven, Salí al almuerzo. Regreso en 15 minutos");
	}
}
