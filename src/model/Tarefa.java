package model;

public class Tarefa implements ITarefa {
    private String titulo;
    private String descricao;
    boolean concluida;

    public Tarefa(String titulo, String descricao){
        this.titulo = titulo;
        this.descricao = descricao;
        concluida = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return String.format("[%s] Tarefa: '%s', Descrição: '%s'",concluida? "X":" " ,titulo,descricao);
    }

    @Override
    public void concluir() {
        concluida = true;
    }
}
