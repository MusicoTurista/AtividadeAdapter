package main;

public class QualidadeConexao implements IQualidade {

    private String qualidade;

    @Override
    public String getQualidade() {
        return qualidade;
    }

    @Override
    public void setQualidade(String qualidade) {
        this.qualidade = qualidade;
    }
}
