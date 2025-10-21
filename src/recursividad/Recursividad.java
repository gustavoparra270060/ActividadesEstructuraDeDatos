package recursividad;

public class Recursividad {

    public static long fibonacci(int n) {
        if (n == 0) return 0;          
        if (n == 1) return 1;          
        return fibonacci(n - 1) + fibonacci(n - 2); 
    }

    public static int mcd(int a, int b) {
        if (b == 0) return a;          
        return mcd(b, a % b);           
    }

    public static int count(Object datos[], int n, Object o) {
        if (n == 0) return 0;           
        if (datos[n - 1].equals(o))     
            return 1 + count(datos, n - 1, o);
        else
            return count(datos, n - 1, o); 
    }

    
    public static void reverse(Object datos[], int inicio, int fin) {
        if (inicio >= fin) return;     
        Object temp = datos[inicio];   
        datos[inicio] = datos[fin];
        datos[fin] = temp;
        reverse(datos, inicio + 1, fin - 1);
    }

    public static void main(String[] args) {
        
        System.out.println("Fibonacci de 5: " + fibonacci(5));
        System.out.println("Fibonacci de 40: " + fibonacci(40));
        
        System.out.println("MCD de 45 y 75: " + mcd(45, 75));
        System.out.println("MCD de 47 y 91: " + mcd(47, 91));

       
        Integer[] nums = {1, 2, 3, 3, 2, 3, 1};
        System.out.println("Ocurrencias de 3: " + count(nums, nums.length, 3));
        System.out.println("Ocurrencias de 1: " + count(nums, nums.length, 1));

        
        Character[] letras = {'A', 'B', 'C', 'B', 'A', 'B', 'D'};
        System.out.println("Ocurrencias de 'C': " + count(letras, letras.length, 'C'));
        System.out.println("Ocurrencias de 'E': " + count(letras, letras.length, 'E'));
        
        Integer[] numeros = {1, 2, 3, 4, 5};
        reverse(numeros, 0, numeros.length - 1);
        System.out.print("Arreglo invertido de números: ");
        for (Object n : numeros) System.out.print(n + " ");
        System.out.println();

        Character[] caracteres = {'A', 'B', 'C', 'D'};
        reverse(caracteres, 0, caracteres.length - 1);
        System.out.print("Arreglo invertido de caracteres: ");
        for (Object c : caracteres) System.out.print(c + " ");
        System.out.println();
    }
}