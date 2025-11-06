import clases.Algoritmos;

public class Application {
    public static void main(String[] args) {
        System.out.println("esPar(4): " + Algoritmos.esPar(4));
        System.out.println("esPar(7): " + Algoritmos.esPar(7));

        System.out.println("esPrimo(1): " + Algoritmos.esPrimo(1));
        System.out.println("esPrimo(2): " + Algoritmos.esPrimo(2));
        System.out.println("esPrimo(17): " + Algoritmos.esPrimo(17));
        System.out.println("esPrimo(21): " + Algoritmos.esPrimo(21));

        String original = "Hola Mundo";
        String reversa = Algoritmos.stringEnReversa(original);
        System.out.println("reversa: " + reversa);

        System.out.println("palindromo (Anita lava la tina): " +
                Algoritmos.esPalindromo("Anita lava la tina"));

        System.out.print("FizzBuzz(15): ");
        Algoritmos.secuenciaFizzBuzz(15);
    }
}