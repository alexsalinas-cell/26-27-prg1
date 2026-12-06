import java.util.Scanner;

public class viajeMarcos {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        final double DISTANCIA_INICIAL_MADRE = 350;
        final double AVANCE_MADRE = 80;

        final double PROBABILIDAD_LLUVIA_FUERTE = 0.1;
        final double PROBABILIDAD_LLUVIA_SUAVE = 0.4;
        final double PROBABILIDAD_MONO_ESCAPA = 0.15;
        final double PROBABILIDAD_MONO_SE_CANSA = 0.25;

        double distanciaRestante = DISTANCIA_INICIAL_MADRE;
        int dias = 0;

        boolean estaViajando = distanciaRestante > 0;

        while (estaViajando) {

            dias++;

            double velocidadMarco = Math.random() * 5 + 10;
            double tiempoMarco = Math.random() * 2 + 8;
            double probabilidadLluvia = Math.random();

            double cambioVelocidad = 1;
            String historia = "BUEN DÍA";

            if (probabilidadLluvia <= PROBABILIDAD_LLUVIA_FUERTE) {

                cambioVelocidad = 0.25;
                historia = "¡LLUVIA FUERTE!";

            } else if (probabilidadLluvia <= PROBABILIDAD_LLUVIA_SUAVE) {

                cambioVelocidad = 0.75;
                historia = "¡LLUVIA SUAVE!";
            }

            if (Math.random() <= PROBABILIDAD_MONO_SE_CANSA) {

                cambioVelocidad = cambioVelocidad * 0.90;
                historia = historia + ". El mono se cansa";
            }

            double cambioTiempo = 0;

            if (Math.random() <= PROBABILIDAD_MONO_ESCAPA) {

                cambioTiempo = -2;
                historia = historia + ". El mono se escapa.";
            }

            tiempoMarco = tiempoMarco + cambioTiempo;
            velocidadMarco = velocidadMarco * cambioVelocidad;

            double avanceDiarioMarco = velocidadMarco * tiempoMarco;

            distanciaRestante = distanciaRestante - avanceDiarioMarco + AVANCE_MADRE;

            System.out.println("Día " + dias);
            System.out.println(historia);
            System.out.println("Marco avanzó " + avanceDiarioMarco);
            System.out.println("Está a " + distanciaRestante + " km de su madre.");
            System.out.println("-".repeat(10));

            estaViajando = distanciaRestante > 0;
        }

        System.out.println("¡Marco se reencuentra con su madre después de " + dias + " días!");

        teclado.close();
    }
}