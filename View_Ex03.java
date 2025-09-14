package view;

import java.util.concurrent.Semaphore;
import controller.Thread03;

public class View_Ex03 {

    public static void main(String[] args) throws InterruptedException {
        int permissoes = 5;
        Semaphore s = new Semaphore(permissoes);

        Thread03[] threads = new Thread03[25];
        int[] pontuacoes = new int[25];

        for (int i = 0; i < 25; i++) {
            threads[i] = new Thread03(i + 1, s);
            threads[i].start();
        }

        for (int i = 0; i < 25; i++) {
            threads[i].join();
            pontuacoes[i] = threads[i].getPontFinal();
        }

        for (int i = 0; i < 25; i++) {
            for (int j = i + 1; j < 25; j++) {
                if (pontuacoes[j] > pontuacoes[i]) {
                    int tempPont = pontuacoes[i];
                    pontuacoes[i] = pontuacoes[j];
                    pontuacoes[j] = tempPont;

                    Thread03 tempThread = threads[i];
                    threads[i] = threads[j];
                    threads[j] = tempThread;
                }
            }
        }

        for (int i = 0; i < 25; i++) {
            System.out.println((i + 1) + "º - Atleta " + threads[i].getAtleta() + " Pontos: " + pontuacoes[i]);
        }
    }
}
