package main;

public class Jogador {

    private IQualidade qualidade;
    private ConexaoAdapter persistencia;

    public Jogador() {
        qualidade = new QualidadeConexao();
        persistencia = new ConexaoAdapter(qualidade);
    }

    public void setQualidade(String qualidadeConexao) {
        qualidade.setQualidade(qualidadeConexao);
        persistencia.salvarQualidade();
    }

    public String getQualidade() {
        return persistencia.recuperarQualidade();
    }

    public int getPing() {
        return persistencia.getPing();
    }
}