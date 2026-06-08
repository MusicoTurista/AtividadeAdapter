package test;

import main.Jogador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JogadorTest {
    @Test
    void deveRetornarQualidadeJogador() {
        Jogador jogador = new Jogador();
        jogador.setQualidade("Excelente");

        assertEquals("Excelente", jogador.getQualidade());
    }

    @Test
    void deveRetornarPingJogador() {
        Jogador jogador = new Jogador();
        jogador.setQualidade("Excelente");

        assertEquals(50, jogador.getPing());
    }
}
