import br.com.alelo.screenmacth.modelos.Episodio;
import br.com.alelo.screenmacth.modelos.Filme;
import br.com.alelo.screenmacth.modelos.Series;
import br.com.alura.screenmatch.calculos.CalculadoraDeTempo;
import br.com.alura.screenmatch.calculos.FiltroDeRecomendacao;

import java.util.ArrayList;

public class Main {
    static void main() {
        Filme meuFilme = new Filme("O poderoso chefao", 1970);
        meuFilme.setDuracaoEmMinutos(180);
        meuFilme.exibiFichaTecnica();

        Series lost = new Series("Lost", 2000);
        lost.setTemporadas(10);
        lost.setEpisodios(10);
        lost.setMinutosPorEpisodio(50);
        lost.exibiFichaTecnica();
        System.out.println("Duracao para maratonar : " + lost.getDuracaoEmMinutos());

        Filme meuFilme2 = new Filme("Avatar", 2023);
        meuFilme2.setDuracaoEmMinutos(200);

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(meuFilme);
        calculadora.inclui(meuFilme2);
        calculadora.inclui(lost);
        System.out.println(calculadora.getTempoTotal());

        FiltroDeRecomendacao filtro = new FiltroDeRecomendacao();
        filtro.filtra(meuFilme);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setSerie(lost);
        episodio.setTotalDeAvaliacoes(300);
        filtro.filtra(episodio);

        var filmeA = new Filme("Dogville", 2003);
        filmeA.setDuracaoEmMinutos(200);
        filmeA.avalia(10);

        ArrayList<Filme> listaDeFilme = new ArrayList<>();
        listaDeFilme.add(filmeA);
        listaDeFilme.add(meuFilme);
        listaDeFilme.add(meuFilme2);

        System.out.println(listaDeFilme.size() + listaDeFilme.get(0).getNome());
        System.out.println(listaDeFilme);
        System.out.println("toString do filme "+ listaDeFilme.get(0).toString());
    }
}
