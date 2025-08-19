package conversor.moedas;

import com.google.gson.Gson;
import java.util.Scanner;

public class Conversor {
    public void iniciar() throws Exception {
        Scanner scanner = new Scanner(System.in);
        Gson gson = new Gson();

        while (true) {
            System.out.println("\n*** Conversor de Moedas ***");
            System.out.println("1. USD → BRL");
            System.out.println("2. EUR → BRL");
            System.out.println("3. BRL → USD");
            System.out.println("4. BRL → EUR");
            System.out.println("5. GBP → BRL");
            System.out.println("6. BRL → GBP");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();

            if (opcao == 0) break;

            String base = "";
            String destino = "";

            switch (opcao) {
                case 1 -> { base = "USD"; destino = "BRL"; }
                case 2 -> { base = "EUR"; destino = "BRL"; }
                case 3 -> { base = "BRL"; destino = "USD"; }
                case 4 -> { base = "BRL"; destino = "EUR"; }
                case 5 -> { base = "GBP"; destino = "BRL"; }
                case 6 -> { base = "BRL"; destino = "GBP"; }
                default -> {
                    System.out.println("Opção inválida.");
                    continue;
                }
            }

            System.out.print("Digite o valor: ");
            double valor = scanner.nextDouble();

            String json = ApiClient.getExchangeRates(base);
            Moeda moeda = gson.fromJson(json, Moeda.class);
            double taxa = moeda.getConversion_rates().get(destino);
            double convertido = valor * taxa;

            System.out.printf("→ %.2f %s = %.2f %s%n", valor, base, convertido, destino);
        }

        System.out.println("Programa finalizado.");
    }
}
