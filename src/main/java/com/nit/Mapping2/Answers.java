package com.nit.Mapping2;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name="ans_value")
@Data
public class Answers {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    @Column(name="ans_id")
    private int id;

    private String answers;

    @ManyToOne
    @JoinColumn(name="que_id")
    @ToString.Exclude
    private Question question;
}
