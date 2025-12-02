import java.util.Scanner;
public class EnvioEcommerce {
    public static boolean validarPeso(double peso) {
        if (peso > 0 && peso <= 50) {
            return true;
        } else {
            return false;
        }
    }
    public static double calcularTarifaBase(double peso) {
        double tarifa = 0;

        if (peso > 0 && peso <= 1) {
            tarifa = 5;
        } else if (peso > 1 && peso <= 5) {
            tarifa = 10;
        } else if (peso > 5 && peso <= 20) {
            tarifa = 20;
        } else if (peso > 20 && peso <= 50) {
            tarifa = 50;
        }
        return tarifa;
    }
    public static double calcularRecargoDistancia(int km) {
        double recargo = 0;

        if (km < 10) {
            recargo = 0;
        } else if (km >= 10 && km <= 50) {
            recargo = 5;
        } else if (km > 50 && km <= 200) {
            recargo = 15;
        } else if (km > 200) {
            recargo = 30;
        }

        return recargo;
    }
    public static double calcularRecargoTipo(String tipo) {
        double recargo = -1;

        if (tipo.equalsIgnoreCase("normal")) {
            recargo = 0;
        } else if (tipo.equalsIgnoreCase("express")) {
            recargo = 15;
        } else if (tipo.equalsIgnoreCase("prioritario")) {
            recargo = 30;
        }

        return recargo;
    }

    public static String generarResumen(double tarifaBase, double recargoDistancia,
                                        double recargoTipo, double totalFinal) {
        String linea = "";
        for (int i = 0; i < 30; i++) {
            linea += "-";
        }

        String resumen = "";
        resumen += linea + "\n";
        resumen += "Tarifa base: $" + tarifaBase + "\n";
        resumen += "Recargo distancia: $" + recargoDistancia + "\n";
        resumen += "Recargo tipo: $" + recargoTipo + "\n";
        resumen += linea + "\n";
        resumen += "TOTAL FINAL: $" + totalFinal + "\n";
        resumen += linea;

        return resumen;
    }
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double peso;
        int km;
        String tipo;
        do {
            System.out.print("Ingrese el peso del paquete (kg): ");
            peso = input.nextDouble();

            if (!validarPeso(peso)) {
                System.out.println("Peso inválido. Debe ser mayor a 0 y máximo 50 kg.");
            }
        } while (!validarPeso(peso));

        // 2. Pedir distancia
        System.out.print("Ingrese la distancia (km): ");
        km = input.nextInt();
        double recargoTipo;
        do {
            System.out.print("Ingrese el tipo de envío (normal / express / prioritario): ");
            tipo = input.next();

            recargoTipo = calcularRecargoTipo(tipo);

            if (recargoTipo == -1) {
                System.out.println("Tipo de envío inválido. Intente nuevamente.");
            }
        } while (recargoTipo == -1);
        double tarifaBase = calcularTarifaBase(peso);
        double recargoDistancia = calcularRecargoDistancia(km);
        double total = tarifaBase + recargoDistancia + recargoTipo;
        String resumen = generarResumen(tarifaBase, recargoDistancia, recargoTipo, total);
        System.out.println("\n" + resumen);
    }
}
