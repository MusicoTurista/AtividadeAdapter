package main;

public class ConexaoAdapter extends ConexaoPing {

    private IQualidade qualidadeConexao;

    public ConexaoAdapter(IQualidade qualidadeConexao) {
        this.qualidadeConexao = qualidadeConexao;
    }

    public String recuperarQualidade() {

        if (this.getPing() <= 50)
            qualidadeConexao.setQualidade("Excelente");
        else if (this.getPing() <= 100)
            qualidadeConexao.setQualidade("Boa");
        else if (this.getPing() <= 200)
            qualidadeConexao.setQualidade("Regular");
        else
            qualidadeConexao.setQualidade("Ruim");

        return qualidadeConexao.getQualidade();
    }

    public void salvarQualidade() {

        if (qualidadeConexao.getQualidade().equals("Excelente"))
            this.setPing(50);
        else if (qualidadeConexao.getQualidade().equals("Boa"))
            this.setPing(100);
        else if (qualidadeConexao.getQualidade().equals("Regular"))
            this.setPing(200);
        else
            this.setPing(300);
    }
}