package exercice;

import java.lang.reflect.Method;

public class AnnotationProcessor {

    public static void afficherMethodes(Object objet) {

        Method[] methodes = objet.getClass().getDeclaredMethods();

        for (Method methode : methodes) {

            if (methode.isAnnotationPresent(Loggable.class)) {

                Loggable log =
                        methode.getAnnotation(Loggable.class);

                System.out.println("Méthode : " + methode.getName());

                System.out.println(
                        "Préfixe : " + log.prefix()
                );
            }
        }
    }
}

