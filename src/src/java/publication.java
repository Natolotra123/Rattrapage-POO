package java;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class publication {
    private LocalDateTime datePublication;
    private String title;
    private String description;
    private String author;
    private Set<message> messages;

    public publication(LocalDateTime now, String photo) {
        this.datePublication = datePublication;
        this.title = title;
        this.description = description;
        this.author = author;
        this.messages = new HashSet<message>();
    }

    public LocalDateTime getDatePublication() {
        return datePublication;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getAuthor() {
        return author;
    }

    public Set<message> getMessages() {
        return messages;
    }

    public void auteurMessage(String utilisateurs, String utilisateur_Anonyme) {
        if (this == null) {
            return;
        }
        auteurMessage(utilisateur_Anonyme, utilisateurs);
    }
}
