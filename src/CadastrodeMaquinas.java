import java.util.Scanner;

public class CadastrodeMaquinas {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        int qtd = 1;

        String[] nomes = new String[qtd];
        int[] potencias = new int[qtd];
        String[] modelo = new String[qtd];

        for (int i = 0; i < qtd; i++) {
            System.out.println("\nCadastro da Máquina " + (i + 1) + ":");
            System.out.println("Nome: ");
            nomes[i] = sc.nextLine();

            System.out.println("Potência em Watts: ");
            potencias[i] = sc.nextInt();
            sc.nextLine();

            System.out.println("Modelo: ");
            modelo[i] = sc.nextLine();

        }

        System.out.println("\n--- Máquinas Cadastradas: ---");
        for (int i = 0; i < qtd; i++) {
            System.out.println("Máquina " + (i + 1) + ": ");
            System.out.println("Nome: " + nomes[i]);
            System.out.println("Potência: " + potencias[i] + "Watts");
            System.out.println("Modelo:" + modelo[i]);
            System.out.println("------------------------------");
        }
    }
    }

