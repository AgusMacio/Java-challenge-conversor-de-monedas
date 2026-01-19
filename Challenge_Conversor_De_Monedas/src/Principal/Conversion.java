package Principal;

import Http.HttpGetApi;
import Monedas.MonedasExchangenerate;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.Scanner;

public class Conversion extends HttpGetApi {
    public void ConversionApiApp() {

        String apiKey = "65c83f802f711e4f269dcc1b";
        String baseUrl = "https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/";
        Scanner scanner = new Scanner(System.in);

        String opcion = "";

        while (!opcion.equals("7")) {

            System.out.println("""
                    *****************************************
                    Bienvenido al Conversor de Monedas
                    *****************************************
                    1) USD -> ARS
                    2) ARS -> USD
                    3) USD -> BRL
                    4) BRL -> USD
                    5) USD -> COP
                    6) COP -> USD
                    7) Salir
                    *****************************************
                    """);

            System.out.print("Elija una opción: ");
            opcion = scanner.nextLine();

            if (opcion.equals("7")) {
                System.out.println("Nos vemos en la próxima conversión!");
                break;
            }

            String from;
            String to;

            switch (opcion) {
                case "1" -> {
                    from = "USD";
                    to = "ARS";
                }
                case "2" -> {
                    from = "ARS";
                    to = "USD";
                }
                case "3" -> {
                    from = "USD";
                    to = "BRL";
                }
                case "4" -> {
                    from = "BRL";
                    to = "USD";
                }
                case "5" -> {
                    from = "USD";
                    to = "COP";
                }
                case "6" -> {
                    from = "COP";
                    to = "USD";
                }
                default -> {
                    System.out.println("Opción inválida");
                    continue;
                }
            }

            System.out.print("Ingrese el monto a convertir: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();

            String busqueda = baseUrl + from + "/" + to + "/" + amount;

            String json = httpBody(busqueda);

            Gson gson = new GsonBuilder().create();
            MonedasExchangenerate resultado =
                    gson.fromJson(json, MonedasExchangenerate.class);

            System.out.println("""
                    -----------------------------------------
                    Resultado de la conversión
                    -----------------------------------------
                    Tasa de cambio: %.2f
                    Resultado final: %.2f
                    -----------------------------------------
                    """.formatted(
                    resultado.conversion_rate(),
                    resultado.conversion_result()
            ));
        }
    }

}

