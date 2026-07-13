package br.com.alelo.screenmacth.modelos;

public class Series extends Titulo{
    private int temporadas;
    private int episodios;
    private boolean ativa;
    private int minutosPorEpisodio;

    public Series(String nome, int anoDeLancamento) {
        super(nome, anoDeLancamento);
    }


    public int getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public int getMinutosPorEpisodio() {
        return minutosPorEpisodio;
    }

    public void setMinutosPorEpisodio(int minutosPorEpisodio) {
        this.minutosPorEpisodio = minutosPorEpisodio;
    }

    @Override
    public int getDuracaoEmMinutos() {
        return temporadas * episodios * minutosPorEpisodio;
    }
}
