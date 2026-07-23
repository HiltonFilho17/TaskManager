package app;

import controller.TaskManager;
import model.Tarefa;
import model.TarefaPrioritaria;
import exceptions.ListaVaziaException;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        int opcao = 0;

        do {
            System.out.println("=== Gerenciador de Tarefas ===");
            System.out.println("1- Criar nova tarefa.");
            System.out.println("2- Listar tarefas.");
            System.out.println("3- Concluir tarefas.");
            System.out.println("4- Excluir tarefa.");
            System.out.println("5- Sair");
            System.out.print("Escolha uma das opções acima: ");


            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao){
                    case 1:
                        System.out.print("Titulo da tarefa: ");
                        String titulo = scanner.nextLine();
                        if(titulo.isEmpty() || titulo.isBlank()){
                            System.out.println("O título da tarefa é obrigatório!");
                            break;
                        } else {
                            System.out.print("Descrição da tarefa: ");
                            String descricao = scanner.nextLine();
                            System.out.print("É uma tarefa prioritária? (s/n): ");
                            String ehPrioridade = scanner.nextLine();
                            if (ehPrioridade.equalsIgnoreCase("s")) {
                                System.out.print("Qual o nível de prioridade? (ALTA/MÉDA/BAIXA): ");
                                String prioridade = scanner.nextLine();
                                manager.criarTarefa(new TarefaPrioritaria(titulo, descricao, prioridade));
                            } else {
                                manager.criarTarefa(new Tarefa(titulo, descricao));
                            }
                        }
                            break;


                    case 2:
                        manager.listarTarefas();
                        break;

                    case 3:
                        manager.listarTarefas();
                        System.out.print("Qual o número da tarefa concluida? ");
                        int tarefaConcluida = Integer.parseInt(scanner.nextLine());
                        manager.concluirTarefa(tarefaConcluida);
                        break;

                    case 4:
                        manager.listarTarefas();
                        System.out.print("Qual tarefa deseja remover? ");
                        int tarefaRemovida = Integer.parseInt(scanner.nextLine());
                        manager.removerTarefa(tarefaRemovida);
                        break;

                    case 5:
                        System.out.println("Finalizando sistema... Até logo!");
                        opcao = 5;
                        break;

                    default:
                        System.out.println("Opção Inválida! Digite um valor entre 1 e 5.");
                }
            } catch (NumberFormatException | ListaVaziaException e){
                System.out.println("Erro: " + e.getMessage());
            }
        } while(opcao != 5);
        scanner.close();
    }
}
