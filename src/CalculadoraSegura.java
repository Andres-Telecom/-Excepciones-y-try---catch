import java.util.Scanner;
import java.util.InputMismatchException;

public class CalculadoraSegura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Ingrese el numerador:");
            int numerador = scanner.nextInt();

            System.out.println("Ingrese el denominador:");
            int denominador = scanner.nextInt();

            int resultado = numerador / denominador;
            System.out.println("Resultado: " + resultado);

        } catch (InputMismatchException e) {
            System.err.println("Error: Debes ingresar un número entero.");
        } catch (ArithmeticException e) {
            System.err.println("Error: No se puede dividir para cero.");
        } finally {
            scanner.close();
            System.out.println("Operación finalizada.");
        }
    }
}