import com.main.entity.Carro.Carro;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma quantidade de carros de até no máximo 50: ");
        int quantidadeCarros = scanner.nextInt();

        while (true) {

            if (quantidadeCarros > 50) {

                System.out.print("Número digitado maior que 50, digite um de 1 à 50: ");
                quantidadeCarros = scanner.nextInt();

            } else if (quantidadeCarros < 1) {

                System.out.print("Número negativo digitado, digite um de 1 à 50: ");
                quantidadeCarros = scanner.nextInt();

            } else {
                break;
            }

        }

        Carro[] carros = new Carro[quantidadeCarros];

        for (int i = 0; i < quantidadeCarros; i++) {

            System.out.printf("Digite o nome do %d° carro: ", i + 1);
            String nomeCarro = scanner.next();

            scanner.nextLine();

            System.out.printf("Digite o valor do %d° carro: ", i + 1);
            double valorCarro = scanner.nextDouble();

            carros[i] = new Carro(nomeCarro, valorCarro);

        }

        scanner.close();

        double sum = 0;
        for (int i = 0; i < quantidadeCarros; i++) {

            sum += carros[i].valor;

        }

        System.out.println("\nLISTA DE TODOS OS CARROS:");
        System.out.println("\nTotal de carros criados: " + quantidadeCarros);
        for (int i = 0; i < quantidadeCarros; i++) {

            System.out.printf("%d° CARRO: %s - R$%.2f\n", i + 1, carros[i].nome, carros[i].valor);

        }
        System.out.printf("Valor somado de todos carros: R$%.2f", sum);

    }

}
