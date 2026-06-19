package sn.iage.isi.repository;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class JpaUtil {

    private static final String PERSISTENCE_UNIT = "jpa-demo-pu";
    private static EntityManagerFactory emf;

    private JpaUtil() {}

    public static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null || !emf.isOpen()) {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT, loadProperties());
        }
        return emf;
    }

    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream is = JpaUtil.class.getClassLoader().getResourceAsStream("local.properties")) {
            if (is == null) throw new RuntimeException("local.properties introuvable — copier local.properties.example et renseigner les identifiants");
            props.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Erreur de lecture de local.properties", e);
        }
        return props;
    }
}
