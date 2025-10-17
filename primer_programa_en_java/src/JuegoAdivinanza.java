import java.util.Random;
import java.util.Scanner;

public class JuegoAdivinanza {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        int numeroSecreto = new Random().nextInt(100);
        int intentosMaximos = 5;
        int intentoActual = 0;
        int numeroIngresado;
        boolean adivinado = false;

        System.out.println("Bienvenido al Juego de Adivinanzas");
        System.out.println("He generado un numero secreto entre 0 y 99. Tienes " + intentosMaximos + " intentos para adininarlo.");
        System.out.println("--------------------------------------------------");

        while (intentoActual < intentosMaximos){
            System.out.println("Intento #" + (intentoActual + 1) + ": Ingresa tu numero: ");

            if (lectura.hasNextInt()) {
                numeroIngresado = lectura.nextInt();
                intentoActual++;

                if (numeroIngresado == numeroSecreto) {
                    System.out.println("Felicidades! Adivinaste el numero " + numeroSecreto + " en " + intentoActual + " intentos.");
                    adivinado = true;
                    break;
                } else if (numeroIngresado > numeroSecreto) {
                    System.out.println("El numero secreto es **MENOR** que " + numeroIngresado);
                } else {
                    System.out.println("El numero secreto es **MAYOR** que " + numeroIngresado);
                }
            }else {
                System.out.println("Entrada no valida. Por favor ingresa un numero entero");
                lectura.next();
            }
        }

        System.out.println("--------------------------------------------------");

        if (!adivinado) {
            System.out.println("😔 ¡Se agotaron tus " + intentosMaximos + " intentos!");
            System.out.println("El número secreto era: " + numeroSecreto);
        }
        lectura.close();
    }
}
