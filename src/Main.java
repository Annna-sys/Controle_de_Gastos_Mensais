import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Qual é o seu orçamento do mês?");
        double orcamento = sc.nextDouble();


        double total = 0;
        int quantidade = 0;

        while (true) {
            System.out.print("digite o valor do gasto (ou 0 para terminar): ");
            double gasto = sc.nextDouble();
            if (gasto == 0) {
            break;
        }
        total += gasto;
        quantidade++;
        }

        double media =total / quantidade;
        System.out.printf("Total gasto: %.2f%n", total);
        System.out.printf("Quantidade de gastos: %d%n", quantidade);
        System.out.printf("Media por gasto: %.2f%n", media);

        if (total > orcamento) {
            System.out.println("Voce estourou o orcamento!");
            System.out.printf("Voce passou %.2f do orcamento.%n", total - orcamento);
        } else {
            System.out.println("Voce ficou dentro do orcamento.");
            System.out.printf("Sobrou %.2f do orcamento.%n", orcamento - total);
        }

        sc.close();
    }
}

