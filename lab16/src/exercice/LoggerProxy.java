package exercice;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

public class LoggerProxy {

    public static Object execute(
            Object objet,
            String nomMethode,
            Class<?>... parametres
    ) throws Exception {

        Method method = objet.getClass()
                .getDeclaredMethod(nomMethode, parametres);

        method.setAccessible(true);

        Loggable annotation = method.getAnnotation(Loggable.class);

        long debut = System.currentTimeMillis();

        Object resultat = method.invoke(objet);

        long fin = System.currentTimeMillis();

        if (annotation != null) {
            long duree = fin - debut;

            System.out.println("[" + annotation.prefix() + "]");
            System.out.println("Méthode : " + nomMethode);
            System.out.println("Heure : " + LocalDateTime.now());
            System.out.println("Durée : " + duree + " ms");
            System.out.println("-------------------------");
        }

        return resultat;
    }
}
