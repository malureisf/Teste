import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int canal, pessoas;
        int totalPessoas = 0;
        int c4 = 0, c5 = 0, c7 = 0, c12 = 0;

        while (true) {
            System.out.print("Digite o número do canal (0 para encerrar): ");
            canal = sc.nextInt();

            if (canal == 0) break;

            System.out.print("Número de pessoas assistindo: ");
            pessoas = sc.nextInt();

            totalPessoas += pessoas;

            switch (canal) {
                case 4: c4 += pessoas; break;
                case 5: c5 += pessoas; break;
                case 7: c7 += pessoas; break;
                case 12: c12 += pessoas; break;
                default: System.out.println("Canal inválido!");
            }
        }

        if (totalPessoas > 0) {
            System.out.println("Audiência:");
            System.out.println("Canal 4: " + (c4 * 100.0 / totalPessoas) + "%");
            System.out.println("Canal 5: " + (c5 * 100.0 / totalPessoas) + "%");
            System.out.println("Canal 7: " + (c7 * 100.0 / totalPessoas) + "%");
            System.out.println("Canal 12: " + (c12 * 100.0 / totalPessoas) + "%");
        } else {
            System.out.println("Nenhum dado foi informado.");
        }

        sc.close();
    }
}