package Questão19;
import java.io.Serializable;
public class Jogador implements Serializable{
    private int linha = 0;
    private int coluna = 0;
    private int pontuacao = 0;
    private boolean[][] visitado = new boolean[6][6];

    public Jogador(){
        visitado [linha] [coluna] = true;
    }

    public int getLinha(){
        return linha;
    }

    public int getColuna(){
        return coluna;
    }

    public int getPontuacao(){
        return pontuacao;
    }

    public boolean [][]getVisitado(){
        return visitado;
    }

    public boolean Mover(char D){
        int novaLinha = linha;
        int novaColuna = coluna;
        switch(D){
            case 'W':
                novaLinha--;
                break;
            case 'S':
                novaLinha++;
                break;
            case 'A':
                novaColuna--;
                break;
            case 'D':
                novaColuna++;
                break;
            default:
                return false;
        }

        if(novaLinha >= 0 && novaLinha < 6 && novaColuna >= 0 && novaColuna < 6 && !visitado[novaLinha][novaColuna]){
            visitado[novaLinha][novaColuna] = true;
            linha = novaLinha;
            coluna = novaColuna;
            return true;
        }
        return false;
    }
    public void Addpontos(int pontos){
        pontuacao += pontos;
    }
}
