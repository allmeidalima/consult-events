import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class EventManager {
    private List<Event> events;
    private static final String FILE_NAME = "events.data";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public EventManager() {
        events = new ArrayList<>();
    }

    public void createEvent(Scanner scanner) {
        System.out.print("Nome do evento: ");
        String name = scanner.nextLine();
        System.out.print("Endereço: ");
        String address = scanner.nextLine();
        System.out.println("Categorias: 1.Festa 2.Esportivo 3.Show 4.Palestra 5.Outros");
        System.out.print("Escolha a categoria (número): ");
        int cat = Integer.parseInt(scanner.nextLine());
        EventCategory category = EventCategory.fromInt(cat);

        System.out.print("Data e hora (formato yyyy-MM-dd HH:mm): ");
        LocalDateTime dateTime = LocalDateTime.parse(scanner.nextLine(), formatter);

        System.out.print("Descrição: ");
        String description = scanner.nextLine();

        Event event = new Event(name, address, category, dateTime, description);
        events.add(event);
        System.out.println("Evento cadastrado com sucesso!");
    }

    public void listEvents() {
        if (events.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }
        events.sort(Comparator.comparing(Event::getDateTime));
        for (int i = 0; i < events.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, events.get(i));
        }
    }

    public void participateEvent(User user, Scanner scanner) {
        listEvents();
        System.out.print("Digite o número do evento para participar: ");
        int idx = Integer.parseInt(scanner.nextLine()) - 1;
        if (idx >= 0 && idx < events.size()) {
            Event event = events.get(idx);
            event.addParticipant(user.getEmail());
            System.out.println("Participação confirmada!");
        } else {
            System.out.println("Evento inválido.");
        }
    }

    public void listUserEvents(User user) {
        boolean found = false;
        for (Event event : events) {
            if (event.isParticipant(user.getEmail())) {
                System.out.println(event);
                found = true;
            }
        }
        if (!found) System.out.println("Você não está participando de nenhum evento.");
    }

    public void cancelParticipation(User user, Scanner scanner) {
        List<Event> userEvents = new ArrayList<>();
        for (Event event : events) {
            if (event.isParticipant(user.getEmail())) userEvents.add(event);
        }
        if (userEvents.isEmpty()) {
            System.out.println("Você não está participando de eventos.");
            return;
        }
        for (int i = 0; i < userEvents.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, userEvents.get(i));
        }
        System.out.print("Digite o número do evento para cancelar participação: ");
        int idx = Integer.parseInt(scanner.nextLine()) - 1;
        if (idx >= 0 && idx < userEvents.size()) {
            userEvents.get(idx).removeParticipant(user.getEmail());
            System.out.println("Participação cancelada.");
        } else {
            System.out.println("Evento inválido.");
        }
    }

    public void listCurrentEvents() {
        LocalDateTime now = LocalDateTime.now();
        boolean found = false;
        for (Event event : events) {
            if (event.getDateTime().isBefore(now.plusMinutes(1)) && event.getDateTime().isAfter(now.minusHours(2))) {
                System.out.println("Evento ocorrendo: " + event);
                found = true;
            }
        }
        if (!found) System.out.println("Nenhum evento ocorrendo no momento.");
    }

    public void listPastEvents() {
        LocalDateTime now = LocalDateTime.now();
        boolean found = false;
        for (Event event : events) {
            if (event.getDateTime().isBefore(now)) {
                System.out.println("Evento já ocorrido: " + event);
                found = true;
            }
        }
        if (!found) System.out.println("Nenhum evento já ocorreu.");
    }

    public void saveEvents() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Event event : events) {
                bw.write(event.getName() + "|");
                bw.write(event.getAddress() + "|");
                bw.write(event.getCategory().name() + "|");
                bw.write(event.getDateTime().format(formatter) + "|");
                bw.write(event.getDescription() + "|");
                bw.write(String.join(",", event.getParticipants()));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar eventos.");
        }
    }

    public void loadEvents() {
        events.clear();
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 6) continue;
                Event event = new Event(
                    parts[0], // nome
                    parts[1], // endereco
                    EventCategory.valueOf(parts[2]), // categoria
                    LocalDateTime.parse(parts[3], formatter), // data/hora
                    parts[4] // descricao
                );
                if (!parts[5].isEmpty()) {
                    for (String email : parts[5].split(",")) {
                        event.addParticipant(email);
                    }
                }
                events.add(event);
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar eventos.");
        }
    }
}