package br.com.alura.screenmatch.calculos;

import br.com.alelo.screenmacth.modelos.Titulo;

public class FiltroDeRecomendacao {

    public void filtra(Classificavel classificavel){
        if (classificavel.getClassificacao() >= 4){
            System.out.println("Esta entre os preferidos do momento");
        } else if(classificavel.getClassificacao() >= 2){
            System.out.println("Muito Bem avaliado no momento");
        } else {
            System.out.println("Coloque na sua lista para ver depois");
        }
    }
}
