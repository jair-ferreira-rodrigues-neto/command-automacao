package org.example;

public class ComandoDesligar implements Comando {
    private Lampada lampada;

    public ComandoDesligar(Lampada lampada) {
        this.lampada = lampada;
    }

    @Override
    public void executar() {
        lampada.desligar();
    }
}