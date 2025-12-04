package td5.personnes;

import java.util.ArrayList;
import java.util.List;

public class TestPersonnes {
    public static void main(String[] args) {

        List<Personne> personnes = new ArrayList<>();

        personnes.add(new Personne("Martin", "Alice", 40));
        personnes.add(new Etudiant("Dupont", "Bob", 20, "Informatique"));
        personnes.add(new Enseignant("Leroy", "Clara", 35, "Mathématiques"));

        for (Personne p : personnes) {
            p.sePresenter(); // polymorphisme
        }
    }
}
