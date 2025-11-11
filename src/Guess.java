import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Guess {
    public static void main(String[] args) {
        int numeroSecreto = new Random().nextInt(100);
        Scanner adivinhaNumero = new Scanner(System.in);
        int palpite = 0;
        System.out.println(numeroSecreto);
        int tentativas = 0;

        for (int i = 0; i < 5; i++) {
            System.out.println("Adivinhe o número  ");
            try {
                palpite = adivinhaNumero.nextInt();
                if (palpite == numeroSecreto) {
                    System.out.println("Você adivinhou o número!");
                    tentativas++;
                    break;
                } else if (palpite < numeroSecreto) {
                    System.out.println("O numero secreto é maior que " + palpite);
                } else {
                    System.out.println("O numero secreto é menor que " + palpite);
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Por favor, digite apenas números inteiros.");
                adivinhaNumero.next();
            }
            tentativas++;
        }


        if (tentativas == 1) {
            System.out.println("Conseguiu em " + tentativas + " tentativa.");
        } else if (tentativas <= 5 && palpite == numeroSecreto) {
            System.out.println("Conseguiu em " + tentativas + " tentativas.");
        } else {
            System.out.println("Não foi dessa vez. Somente 5 tentativas são permitidas.");
        }

        adivinhaNumero.close();
    }
}
