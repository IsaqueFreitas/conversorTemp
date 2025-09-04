import java.util.Scanner;

public class TempConverter {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double c, f;
        String opcao;

        do {
            System.out.println("digite a temperatura em celcius");
            c = scanner.nextDouble();

            double fhrenheit = ((c * 9) / 5) + 32;

            System.out.printf("A temperatura em C, convertido ficará no valor: %.2f%n", fhrenheit);

            System.out.println("Deseja continuar? (s/n): ");
            opcao = scanner.next();

        } while (opcao.equalsIgnoreCase("s"));

        System.out.println("Programa encerrado.");






    }
}
