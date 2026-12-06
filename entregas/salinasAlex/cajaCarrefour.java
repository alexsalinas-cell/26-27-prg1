import java.util.Scanner;

public class cajaCarrefour {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        final double HORA_APERTURA = 9.0;
        final double HORA_CIERRE = 21.0;
        final double MINUTO = 1.0 / 60.0;
        double horaActual = HORA_APERTURA;
        boolean estaAbierto = true;

        int fila = 0;
        final double PROBABILIDAD_LLEGADA = 0.6;

        int caja1 = 0, caja2 = 0, caja3 = 0, caja4 = 0;
        final int MINIMO_ARTICULOS = 5;
        final int MAXIMO_ARTICULOS = 15;

        boolean haLlegado;

        do {

            horaActual = horaActual + MINUTO;
            estaAbierto = horaActual < HORA_CIERRE;
            haLlegado = false;

            if (Math.random() < PROBABILIDAD_LLEGADA) {
                fila++;
                haLlegado = true;
            }

            if (fila > 0 && caja1 <= 0) {
                fila--;
                caja1 = (int)(Math.random() * (MAXIMO_ARTICULOS - MINIMO_ARTICULOS)) + MINIMO_ARTICULOS;
            }

            if (fila > 0 && caja2 <= 0) {
                fila--;
                caja2 = (int)(Math.random() * (MAXIMO_ARTICULOS - MINIMO_ARTICULOS)) + MINIMO_ARTICULOS;
            }

            if (fila > 0 && caja3 <= 0) {
                fila--;
                caja3 = (int)(Math.random() * (MAXIMO_ARTICULOS - MINIMO_ARTICULOS)) + MINIMO_ARTICULOS;
            }

            if (fila > 0 && caja4 <= 0) {
                fila--;
                caja4 = (int)(Math.random() * (MAXIMO_ARTICULOS - MINIMO_ARTICULOS)) + MINIMO_ARTICULOS;
            }

            if (caja1 > 0) {
                caja1--;
            }

            if (caja2 > 0) {
                caja2--;
            }

            if (caja3 > 0) {
                caja3--;
            }

            if (caja4 > 0) {
                caja4--;
            }

            mostrarCabecera(horaActual, fila, haLlegado);

            describirCaja(caja1, 1);
            describirCaja(caja2, 2);
            describirCaja(caja3, 3);
            describirCaja(caja4, 4);

            String entradaUsuario = teclado.nextLine();

        } while (estaAbierto);
    }

    private static void describirCaja(int caja, int numeroCaja) {
        final String ARTICULO = "[!]";
        System.out.println("Caja[" + numeroCaja + "] = " + ARTICULO.repeat(caja));
    }

    private static void mostrarCabecera(double horaActual, int fila, boolean haLlegado) {
        final int DECIMALES = 100;
        final String CLIENTE = "O-";

        System.out.println("=".repeat(40));
        System.out.println("[" + (double) Math.round(horaActual * DECIMALES) / DECIMALES + "]");

        if (haLlegado) {
            System.out.println("¡Llega una persona!");
        } else {
            System.out.println("No ha llegado nadie");
        }

        System.out.println("FILA: " + CLIENTE.repeat(fila) + " ");
        System.out.println("     " + "=".repeat(35));
    }
}