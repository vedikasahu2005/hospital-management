package com.codingshuttle.youtube.hospitalMangement.entity;

import com.codingshuttle.youtube.hospitalMangement.entity.type.BloodGroup;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@ToString
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

@Table(
        uniqueConstraints = {
                @UniqueConstraint(name ="unique_patient_email",columnNames = {"email"}),
        @UniqueConstraint(name ="unique_patient_name_birthdate",columnNames = {"name","birthDate"})
        }
)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,length = 40)
    private String name;
    private String email;
    private LocalDate birthDate;
    private String gender;
    @Enumerated(EnumType.STRING)
    @Column(name = "blood_group")
    private BloodGroup bloodGroup;
}

