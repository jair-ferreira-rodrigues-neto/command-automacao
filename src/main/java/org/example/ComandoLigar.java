package org.example;

public class ComandoLigar implements Comando {
    private Lampada lampada;

    public ComandoLigar(Lampada lampada) {
        this.lampada = lampada;
    }

    @Override
    public void executar() {
        lampada.ligar();
    }
}