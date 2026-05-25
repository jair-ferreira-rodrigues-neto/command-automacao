package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CommandTest {

    @Test
    public void testLigarLampada() {
        Lampada lampadaSala = new Lampada();
        Comando ligar = new ComandoLigar(lampadaSala);
        ControleRemoto controle = new ControleRemoto();

        controle.setComando(ligar);
        controle.pressionarBotao();

        assertTrue(lampadaSala.isLigada());
    }

    @Test
    public void testDesligarLampada() {
        Lampada lampadaQuarto = new Lampada();
        lampadaQuarto.ligar();

        Comando desligar = new ComandoDesligar(lampadaQuarto);
        ControleRemoto controle = new ControleRemoto();

        controle.setComando(desligar);
        controle.pressionarBotao();

        assertFalse(lampadaQuarto.isLigada());
    }
}