import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Event {
    private String name;
    private String address;
    private EventCategory category;
    private LocalDateTime dateTime;
    private String description;
    private List<String> participants;

    public Event(String name, String address, EventCategory category, LocalDateTime dateTime, String description) {
        this.name = name;
        this.address = address;
        this.category = category;
        this.dateTime = dateTime;
        this.description = description;
        this.participants = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public EventCategory getCategory() { return category; }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getDescription() { return description; }
    public List<String> getParticipants() { return participants; }

    public void addParticipant(String userEmail) {
        if (!participants.contains(userEmail)) participants.add(userEmail);
    }

    public void removeParticipant(String userEmail) {
        participants.remove(userEmail);
    }

    public boolean isParticipant(String userEmail) {
        return participants.contains(userEmail);
    }

    @Override
    public String toString() {
        return String.format("Nome: %s | Endereço: %s | Categoria: %s | Data/Hora: %s | Descrição: %s",
                name, address, category, dateTime.toString(), description);
    }
}