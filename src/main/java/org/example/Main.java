import java.io.IOException;
import java.util.Map;
import java.util.Scanner;

public class Main{

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ApiService apiService = new ApiService();

        String[] moedas = {"BRL", "USD", "EUR", "JPY", "GBP", "ARS"};

        try {

            System.out.println("Bem-vindo ao Conversor de Moedas!");
            System.out.println("Por favor, insira sua chave da API (API Key) do ExchangeRate-API:");
            String apiKey = scanner.nextLine().trim();

            System.out.println("\n--- Moedas Disponíveis ---");

            for (String moeda : moedas) {
                System.out.print(moeda + " | ");
            }
            System.out.println("\n\nDigite a moeda de ORIGEM (ex: BRL):");
            String moedaBase = scanner.nextLine().toUpperCase();

            System.out.println("Buscando taxas de câmbio para " + moedaBase + "...");
            ApiResponse response = apiService.getRates(apiKey, moedaBase);
            Map<String, Double> rates = response.getConversionRates();
            System.out.println("Taxas carregadas com sucesso!");


            System.out.println("\nDigite a moeda de DESTINO (ex: USD):");
            String moedaDestino = scanner.nextLine().toUpperCase();

            System.out.println("Digite o valor a ser convertido:");
            double valor = scanner.nextDouble();

            if (rates.containsKey(moedaDestino)) {
                double taxaConversao = rates.get(moedaDestino);
                double valorConvertido = valor * taxaConversao;

                System.out.println("\n------------------------------");
                System.out.println("   Resultado da Conversão   ");
                System.out.println("------------------------------");
                System.out.printf("%.2f %s equivalem a %.2f %s\n",
                        valor, moedaBase, valorConvertido, moedaDestino);
                System.out.printf("Taxa de câmbio utilizada: 1 %s = %.4f %s\n",
                        moedaBase, taxaConversao, moedaDestino);
                System.out.println("------------------------------");

            } else {
                System.out.println("Erro: A moeda de destino '" + moedaDestino + "' não foi encontrada.");
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("Erro ao se comunicar com a API de câmbio: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Ocorreu um erro inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}