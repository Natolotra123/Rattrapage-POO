package java;

import java.time.LocalDateTime;
import java.util.Set;

public class message {
    private String texte;
    private LocalDateTime date;
    private boolean confidentiel;
    private Set<utilisateurs> id;

    public message(String texte, LocalDateTime date, boolean confidentiel, Set<utilisateurs> id) {
        this.texte = texte;
        this.date = date;
        this.confidentiel = confidentiel;
        this.id = id;
    }

    public String getTexte() {
        return texte;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public boolean isConfidentiel() {
        return confidentiel;
    }
    public Set<utilisateurs> getId() {
        return id;
    }
}
