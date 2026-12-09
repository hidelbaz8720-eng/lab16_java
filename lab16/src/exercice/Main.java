package exercice;


public class Main {

    @Loggable(prefix = "EXECUTION")
    public void calculer() {

        System.out.println("Calcul en cours...");

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Loggable(prefix = "TRAITEMENT")
    public void afficherMessage() {

        System.out.println("Bonjour depuis Java !");
    }

    public static void main(String[] args) throws Exception {

        Main programme = new Main();

        // Détection des annotations
        AnnotationProcessor.afficherMethodes(programme);

        System.out.println("\n=== Journalisation ===");

        // Exécution des méthodes
        LoggerProxy.execute(programme, "calculer");

        LoggerProxy.execute(programme, "afficherMessage");
    }
}
