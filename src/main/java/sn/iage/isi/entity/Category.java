package sn.iage.isi.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "category")

public class Category extends BaseEntity {
        private String name;
        private Boolean state;
}
