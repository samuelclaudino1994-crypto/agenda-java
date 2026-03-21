import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        Scanner scanner = new Scanner(System.in);

        
        agenda.adicionarContato(new Contato("Pessoa 1", "11111-11111", "pessoa1@gmail.com"));
        agenda.adicionarContato(new Contato("Pessoa 2", "22222-22222", "pessoa2@gmail.com"));

        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Adicionar contato");
            System.out.println("2 - Listar contatos");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpa buffer

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Telefone: ");
                String telefone = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();

                Contato c = new Contato(nome, telefone, email);
                agenda.adicionarContato(c);

            } else if (opcao == 2) {
                agenda.listarContatos();
            }

        } while (opcao != 3);

        System.out.println("Programa encerrado!");
        scanner.close();
    }
}