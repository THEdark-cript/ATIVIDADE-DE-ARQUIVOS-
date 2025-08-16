package Questão19;

import java.io.*;
import java.util.Random;
import java.util.Scanner;

public class Jogo implements Serializable {
    private static final long serialVersionUID = 1L;

    private Elementotabuleiro[][] tabuleiro = new Elementotabuleiro[6][6];
    private transient Scanner sc = new Scanner(System.in);
    private transient Random gerador = new Random();

    private Jogador jogador;

    public Jogo() {
        Inicializartabuleiro();
        Addtesouros();
        Addarmadilhas();
        jogador = new Jogador();
    }

    public void Inicializartabuleiro() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                tabuleiro[i][j] = new Vazio();
            }
        }
    }

    public void Addtesouros() {
        for (int i = 0; i < 3; i++) {
            int x = gerador.nextInt(6);
            int y = gerador.nextInt(6);
            if (tabuleiro[x][y] instanceof Vazio) {
                tabuleiro[x][y] = new Tesouro();
            } else {
                i--;
            }
        }
    }

    public void Addarmadilhas() {
        for (int i = 0; i < 3; i++) {
            int x = gerador.nextInt(6);
            int y = gerador.nextInt(6);
            if (tabuleiro[x][y] instanceof Vazio) {
                tabuleiro[x][y] = new Armadilha();
            } else {
                i--;
            }
        }
    }

    public void Jogar() {
        sc = new Scanner(System.in);
        int movimentos = 0;
        int tesourosEncontrados = 0;

        while (movimentos < 10 && tesourosEncontrados < 3) {
            System.out.println("Movimentos restantes:" + (10 - movimentos));
            System.out.println("PONTUAÇÃO ATUAL:" + jogador.getPontuacao());
            mostrarTabuleiro(jogador.getVisitado(), jogador);
            System.out.println("DIGITE O MOVIMENTO (W/A/S/D):");
            char comando = sc.next().toUpperCase().charAt(0);

            boolean moveu = jogador.Mover(comando);
            if (moveu) {
                movimentos++;
                int linha = jogador.getLinha();
                int coluna = jogador.getColuna();

                Elementotabuleiro atual = tabuleiro[linha][coluna];
                int pontos = atual.interagir();
                jogador.Addpontos(pontos);

                System.out.println("ESSA CASA ESTÁ VAZIA CONTINUE EM FRENTE!:" + atual.simbolo());

                if (atual instanceof Tesouro) {
                    tesourosEncontrados++;
                    System.out.println("VOCÊ ENCONTROU UM TESOURO! PONTOS ATUAIS: " + jogador.getPontuacao());
                } else if (atual instanceof Armadilha) {
                    System.out.println("CUIDADO! VOCÊ CAIU EM UMA ARMADILHA! PONTOS ATUAIS: " + jogador.getPontuacao());
                }

              salvarEstado(); 
            } else {
                System.out.println("MOVIMENTO INVÁLIDO! VOCÊ JÁ VISITOU ESSA CASA!");
            }
        }

        System.out.println(tesourosEncontrados == 3
            ? "PARABÉNS! VOCÊ ENCONTROU TODOS OS TESOUROS!"
            : "JOGO ENCERRADO! VOCÊ NÃO ENCONTROU TODOS OS TESOUROS.");

        deletarSave();
        sc.close();
    }

    public void mostrarTabuleiro(boolean[][] visitado, Jogador jogador) {
        for (int i = 0; i < 6; i++) {
            for (int k = 0; k < 6; k++) {
                if (i == jogador.getLinha() && k == jogador.getColuna()) {
                    System.out.print("M ");
                } else if (visitado[i][k]) {
                    System.out.print(tabuleiro[i][k].simbolo() + " ");
                } else {
                    System.out.print("() ");
                }
            }
            System.out.println();
        }
    }

    
    public void salvarEstado() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("jogo.dat"))) {
            out.writeObject(this);
            System.out.println("Jogo salvo automaticamente!!!!!.");
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }


    public static Jogo carregarEstado() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("jogo.dat"))) {
            Jogo jogo = (Jogo) in.readObject();
            System.out.println("Jogo carregado com sucesso.");
            return jogo;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar: " + e.getMessage());
            return null;
        }
    }


    public static void deletarSave() {
        File file = new File("jogo.dat");
        if (file.exists()) file.delete();
    }
}
