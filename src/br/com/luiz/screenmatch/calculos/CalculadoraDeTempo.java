package br.com.luiz.screenmatch.calculos;

import br.com.luiz.screenmatch.modelos.Filme;
import br.com.luiz.screenmatch.modelos.Serie;
import br.com.luiz.screenmatch.modelos.Titulo;

public class CalculadoraDeTempo {
    private int tempoTotal = 0;

    public int getTempoTotal() {
        return tempoTotal;
    }
//    public void  inclui (Filme f){
//        tempoTotal +=f.getDuracaoEmMinutos();
//
//        }
//    public void  inclui (Serie s){
//        tempoTotal +=s.getDuracaoEmMinutos();
//
//   }
    //chamo titulo pq titulo passa film e serie assim nao preciso fazer 2 voids
    public void inclui(Titulo titulo){
        System.out.println("Adicionando duração em minutos de :" + titulo);
        this.tempoTotal += titulo.getDuracaoEmMinutos();
    }

}

