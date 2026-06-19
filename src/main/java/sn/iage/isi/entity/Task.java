package sn.iage.isi.entity;

import java.time.Instant;

import jakarta.persistence.*;
import lombok.*;
import sn.iage.isi.enums.Priority;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder

public class Task {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    @Column(nullable = false, unique = true, length = 100,name = "name")
    private String title;
    private String description;
    @Column(columnDefinition = "boolean default false")
    private boolean completed;
    @Column(name = "created_at")
    private Instant createdAt;
    @Enumerated(EnumType.STRING)
    private Priority priority;
}
