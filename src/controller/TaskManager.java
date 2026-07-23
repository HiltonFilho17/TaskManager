package controller;

import exceptions.ListaVaziaException;
import model.Tarefa;
import model.TarefaPrioritaria;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Tarefa> listaTarefas;

    public TaskManager(){
        this.listaTarefas = new ArrayList<>();
    }

    public void criarTarefa(Tarefa tarefa){
        listaTarefas.add(tarefa);
        System.out.println("Tarefa adicionada com sucesso.");
    }
    public void removerTarefa(int index)  {
        int posicao = index - 1;
        if (posicao > 0 && posicao < listaTarefas.size()){
            listaTarefas.remove(posicao);
        } else {
            System.out.println("Erro: Número de tarefa inválido.");;
        }
    }
    public void listarTarefas() throws ListaVaziaException {
        if(listaTarefas.isEmpty()){
            throw new ListaVaziaException("A lista de tarefas está vazia.");
        } else {
            for(int i = 0; i < listaTarefas.size(); i++){
                System.out.println((i+1)+ "-> "+ listaTarefas.get(i));
            }
        }
    }
    public void concluirTarefa(int index){
        int posicao = index - 1;
        if(posicao >= 0 && posicao <= listaTarefas.size()){
            listaTarefas.get(posicao).concluir();
        } else {
            throw new ArrayIndexOutOfBoundsException();
        }
    }
}
