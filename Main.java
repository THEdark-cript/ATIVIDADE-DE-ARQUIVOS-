
package Questão19;

import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Jogo jogo;

        if (new File("jogo.dat").exists()) {
            System.out.println("Deseja continuar de onde parou? (S/N)");
            String resposta = sc.nextLine().toUpperCase();

            if (resposta.equals("S")) {
                jogo = Jogo.carregarEstado();
                if (jogo == null) {
                    System.out.println("Erro ao carregar. Iniciando novo jogo...");
                    jogo = new Jogo();
                }
            } else {
                jogo = new Jogo();
            }
        } else {
            jogo = new Jogo();
        }

        jogo.Jogar();
        sc.close();
    }
}
