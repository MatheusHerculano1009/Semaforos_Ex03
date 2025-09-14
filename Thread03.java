package controller;

import java.util.concurrent.Semaphore;

public class Thread03 extends Thread {
    
    private int atleta;
    private int pontTiros;
    private int pontFinal;
    private Semaphore s;

    public Thread03(int atleta, Semaphore s) {
        this.atleta = atleta;
        this.s = s;
        this.pontTiros = 0;
        this.pontFinal = 250;
    }

    public void run() {
        Corrida();
        
        
        try {
            s.acquire();
            Tiro();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            s.release();
        }
        
        
        Ciclismo();
        pontFinal += pontTiros;
        pontFinal -= 10;
    }

    private void Corrida() {
        int total = 3000;
        int percorrido = 0;
        int tempo = (int) (Math.random() * 6) + 20;
        while (percorrido < total) {
            try { sleep(30); } catch (Exception e) {}
            percorrido += tempo;
        }
    }

    private void Tiro() {
        for (int i = 1; i <= 3; i++) {
            int tempo = (int) (Math.random() * 2501) + 500;
            try { sleep(tempo); } catch (Exception e) {}
            pontTiros += (int) (Math.random() * 11);
        }
    }

    private void Ciclismo() {
        int total = 5000;
        int percorrido = 0;
        int tempo = (int) (Math.random() * 11) + 30;
        while (percorrido < total) {
            try { sleep(40); } catch (Exception e) {}
            percorrido += tempo;
        }
    }

    public int getAtleta() { return atleta; }
    public int getPontFinal() { return pontFinal; }
}
