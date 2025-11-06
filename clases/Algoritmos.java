package clases;

public class Algoritmos {

    public static boolean esPar(int n) {
        return n % 2 == 0;
    }

    public static boolean esPrimo(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static String stringEnReversa(String s) {
        if (s == null) return null;
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = s.length() - 1; i >= 0; i--) sb.append(s.charAt(i));
        return sb.toString();
    }

    public static boolean esPalindromo(String t) {
        if (t == null) return false;
        String x = t.replaceAll("[^\\p{L}\\p{Nd}]", "").toLowerCase();
        int i = 0, j = x.length() - 1;
        while (i < j) if (x.charAt(i++) != x.charAt(j--)) return false;
        return true;
    }

    public static void secuenciaFizzBuzz(int n) {
        StringBuilder out = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            boolean f = (i % 3 == 0), b = (i % 5 == 0);
            out.append(f && b ? "FizzBuzz" : f ? "Fizz" : b ? "Buzz" : Integer.toString(i));
            if (i < n) out.append(' ');
        }
        System.out.println(out.toString());
    }
}