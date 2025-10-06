package java;

public class utilisateurs {
    private String id;
    private String nom;
    private String prenom;
    private String email;

    public utilisateurs(String id) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }
}
