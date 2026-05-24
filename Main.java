import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static ArrayList<Tarefas> tarefas = new ArrayList<>();

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0){
            System.out.println("""
                1 - Adicionar tarefa
                2 - Listar tarefas
                3 - Concluir tarefa
                0 - Sair
                """);
            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

            } catch (InputMismatchException e) {
                System.out.println("Opção inválida.");
                scanner.nextLine();
            }


            switch (opcao){
                case 1 -> adicionarTarefa(scanner);
                case 2 -> listarTarefa();
                case 3 -> concluirTarefa(scanner);
                case 0 -> System.out.println("Adeus :)");
                default -> System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }

    static void adicionarTarefa(Scanner scanner){

        String tarefa = "";
        System.out.println("Adicionando Tarefa");
        System.out.print("Nome da Tarefa : ");
        tarefa = scanner.nextLine();
        tarefas.add(new Tarefas(tarefa,false));

        System.out.println("Criado com sucesso!");
        System.out.println("------------");


    }

    static void listarTarefa(){
        System.out.println("------------");
        System.out.println("Tarefas");
        tarefas.stream()
                .map(u -> u.getId()+ " - " + u.getTitulo() + " |  concluido : " + u.isConcluida())
                .forEach(System.out::println);
        System.out.println("------------");

    }

    static void concluirTarefa(Scanner scanner){

        int opcao = -1;
        while (opcao != 0){

            System.out.println("------------");
            System.out.println("Qual tarefa deseja concluir?");

            tarefas.stream()
                    .filter(u -> !u.isConcluida())
                    .map(u -> u.getId()+ "-" + u.getTitulo())
                    .forEach(System.out::println);

            System.out.println("Digite o id da tarefa para concluir ou 0 para sair");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                if (opcao == 0) {
                    System.out.println("Voltando...");
                    break;
                } else {
                    int opcaofinal = opcao;

                    tarefas.stream()
                                    .filter(t -> t.getId() == opcaofinal)
                                            .findFirst()
                                                    .ifPresent(Tarefas::concluir);

                    System.out.println("Tarefa concluida!");
                }

                break;

            } catch (InputMismatchException e ){
                System.out.println("É necessario passar uma informação valida.");
                scanner.nextLine();
            }
        }
    }
}
