package sn.iage.isi.repository;

import jakarta.persistence.EntityManagerFactory;

public class TaskRepository {
    private final EntityManagerFactory emf;

    public TaskRepository() {
        this.emf = JpaUtil.getEntityManagerFactory();
    }
}
