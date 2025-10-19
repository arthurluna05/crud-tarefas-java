import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TarefaApp {
    private static List<Tarefa> tarefas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean rodando = true;

        while (rodando) {
            mostrarMenu();
            int opcao = lerInt("Escolha a opção: ");

            switch (opcao) {
                case 1: adicionarTarefa(); break;
                case 2: listarTarefas(); break;
                case 3: atualizarTarefa(); break;
                case 4: removerTarefa(); break;
                case 5: concluirTarefa(); break;
                case 0:
                    rodando = false;
                    System.out.println("Saindo... até mais!");
                    break;
                default: System.out.println("Opção inválida!");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE TAREFAS ===");
        System.out.println("1 - Adicionar tarefa");
        System.out.println("2 - Listar tarefas");
        System.out.println("3 - Atualizar tarefa");
        System.out.println("4 - Remover tarefa");
        System.out.println("5 - Concluir tarefa");
        System.out.println("0 - Sair");
    }

    private static int lerInt(String mensagem) {
        System.out.print(mensagem);
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // limpar buffer
        return valor;
    }

    private static void adicionarTarefa() {
        System.out.print("Descrição da tarefa: ");
        String desc = scanner.nextLine();
        tarefas.add(new Tarefa(desc));
        System.out.println("✅ Tarefa adicionada!");
    }

    private static void listarTarefas() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }
        System.out.println("\n--- Lista de Tarefas ---");
        for (int i = 0; i < tarefas.size(); i++) {
            System.out.println((i + 1) + ". " + tarefas.get(i));
        }
    }

    private static void atualizarTarefa() {
        listarTarefas();
        int idx = lerInt("Número da tarefa que deseja atualizar: ") - 1;

        if (idx >= 0 && idx < tarefas.size()) {
            System.out.print("Nova descrição: ");
            String novaDesc = scanner.nextLine();
            tarefas.get(idx).setDescricao(novaDesc);
            System.out.println("✅ Tarefa atualizada!");
        } else {
            System.out.println("Tarefa inválida!");
        }
    }

    private static void removerTarefa() {
        listarTarefas();
        int idx = lerInt("Número da tarefa que deseja remover: ") - 1;

        if (idx >= 0 && idx < tarefas.size()) {
            tarefas.remove(idx);
            System.out.println("✅ Tarefa removida!");
        } else {
            System.out.println("Tarefa inválida!");
        }
    }

    private static void concluirTarefa() {
        listarTarefas();
        int idx = lerInt("Número da tarefa que deseja concluir: ") - 1;

        if (idx >= 0 && idx < tarefas.size()) {
            tarefas.get(idx).concluir();
            System.out.println("✅ Tarefa marcada como concluída!");
        } else {
            System.out.println("Tarefa inválida!");
        }
    }
}
