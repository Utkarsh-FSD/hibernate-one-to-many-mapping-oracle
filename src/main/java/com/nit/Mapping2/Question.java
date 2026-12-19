package com.nit.Mapping2;

import java.util.List;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name="que_value")
@Data
public class Question {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    @Column(name="que_id")
    private int id;

    private String quetions;

    @OneToMany
    @ToString.Exclude
    private List<Answers> answer;
}
