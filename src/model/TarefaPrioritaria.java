package model;

public class TarefaPrioritaria extends Tarefa{
    private String prioridade;

    public TarefaPrioritaria(String titulo, String descricao, String prioridade){
        super(titulo, descricao);
        this.prioridade = prioridade;
    }

    public String getPrioridade() {
        return prioridade;
    }

    @Override
    public String toString() {
        return String.format("[%s] Prioridade: '%s' ,Tarefa: '%s', Descrição: '%s'",concluida? "X":" " ,prioridade,
                getTitulo(),getDescricao());
    }
}

