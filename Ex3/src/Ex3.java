
import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;
        double peso, altura;

        int somaIdades = 0;
        int acima90eBaixo = 0;
        int entre10e30 = 0;
        int entre10e30_acima190 = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Pessoa " + i);

            System.out.print("Idade: ");
            idade = sc.nextInt();

            System.out.print("Peso: ");
            peso = sc.nextDouble();

            System.out.print("Altura: ");
            altura = sc.nextDouble();

            somaIdades += idade;

            if (peso > 90 && altura < 1.50) {
                acima90eBaixo++;
            }

            if (idade >= 10 && idade <= 30) {
                entre10e30++;
                if (altura > 1.90) {
                    entre10e30_acima190++;
                }
            }
        }

        double mediaIdade = somaIdades / 10.0;

        System.out.println("\nResultados:");
        System.out.println("Média das idades: " + mediaIdade);
        System.out.println("Pessoas com peso > 90kg e altura < 1.50m: " + acima90eBaixo);

        if (entre10e30 > 0) {
            double porcentagem = (entre10e30_acima190 * 100.0) / entre10e30;
            System.out.println("Porcentagem (10 a 30 anos com altura > 1.90m): " + porcentagem + "%");
        } else {
            System.out.println("Nenhuma pessoa entre 10 e 30 anos.");
        }

        sc.close();
    }
}