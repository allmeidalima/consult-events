import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EventManager eventManager = new EventManager();
        eventManager.loadEvents();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Bem-vindo ao Sistema de Eventos da Cidade!");
        System.out.print("Cadastre-se para continuar.\nNome: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Cidade: ");
        String city = scanner.nextLine();

        User user = new User(name, email, city);

        int option;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Cadastrar evento");
            System.out.println("2. Listar todos eventos");
            System.out.println("3. Participar de evento");
            System.out.println("4. Visualizar meus eventos");
            System.out.println("5. Cancelar participação");
            System.out.println("6. Eventos ocorrendo agora");
            System.out.println("7. Eventos já ocorridos");
            System.out.println("8. Sair");
            System.out.print("Escolha uma opção: ");
            option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1:
                    eventManager.createEvent(scanner);
                    break;
                case 2:
                    eventManager.listEvents();
                    break;
                case 3:
                    eventManager.participateEvent(user, scanner);
                    break;
                case 4:
                    eventManager.listUserEvents(user);
                    break;
                case 5:
                    eventManager.cancelParticipation(user, scanner);
                    break;
                case 6:
                    eventManager.listCurrentEvents();
                    break;
                case 7:
                    eventManager.listPastEvents();
                    break;
                case 8:
                    eventManager.saveEvents();
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (option != 8);

        scanner.close();
    }
}