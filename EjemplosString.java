/**
 * Ejemplos de uso de String
 *
 * @author profe
 */
public class EjemplosString {
    public static void main(String[] args) {
        System.out.println("\nEjemplo 1");
        System.out.println("En la posición 2 de \"berenjena\" está la letra "
                + "berenjena".charAt(2)); //El método getChars en Java se utiliza para copiar caracteres de una cadena (String) a un arreglo de caracteres (char[]).
                                                // Se necesita especificar el índice de inicio y el número de caracteres a copiar.
        System.out.println("\nEjemplo 2");
        String frase = "Hola caracola.";
        char[] trozo = new char[10];
        trozo[0] = 'z';
        trozo[1] = 'z';
        trozo[2] = 'z';
        frase.getChars(2, 7, trozo, 1);
        System.out.print("El array de caracteres vale ");
        System.out.println(trozo);
        System.out.println("\nEjemplo 3");
        System.out.println("La secuencia \"co\" aparece en la frase en la posición "
                + frase.indexOf("co"));//idexOf: dice donde está
        System.out.println("\nEjemplo 4");
        System.out.println("La palabra \"murciélago\" tiene "
                + "murciélago".length() + " letras");
        System.out.println("\nEjemplo 5");
        String frase2 = frase.replace('o', 'u'); //cambia valores
        System.out.println(frase2);
        System.out.println("\nEjemplo 6");
        frase2 = frase.substring(3, 10);     //substring: se utiliza para extraer una parte de una cadena (String).
                        // Permite crear una nueva cadena que es una subsecuencia de la cadena original, especificando los índices de inicio y, opcionalmente, de fin.
        System.out.println(frase2);
        System.out.println("\nEjemplo 7");
        System.out.println(frase.toLowerCase());
        System.out.println("\nEjemplo 8");
        System.out.println(frase.toUpperCase());
    }
}