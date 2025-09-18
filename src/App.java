import java.util.Scanner;

public class App {

    static int fibonacci(int n){
        if(n<=1) return 1;
        return fibonacci(n-1)+fibonacci(n-2);
    }
    
    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);
        int numero;

        System.out.println("Ingresa un número de posición para la serie fibonacci: ");
        numero = leer.nextInt();

        for(int i=0;i<=numero;i++){
            System.out.print(fibonacci(i));
        }
    }
}
