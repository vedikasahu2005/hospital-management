package com.codingshuttle.youtube.hospitalMangement.repository;

import com.codingshuttle.youtube.hospitalMangement.entity.Patient;
import com.codingshuttle.youtube.hospitalMangement.entity.type.BloodGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public interface PatientRepository extends JpaRepository <Patient,Long> {
    Patient findByName(String name);

    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);

    List<Patient> findByBirthDateBetween(LocalDate startDate, LocalDate endDate);

    List<Patient> findByNameContaining(String query);

@Query("select p FROM Patient p where p.bloodGroup =?1")
 List<Patient>findByBloodGroup(@Param("bloodGroup") BloodGroup bloodGroup);

    @Query("select p from Patient p where p.birthDate > :birthDate")
    List<Patient> findByBornAfterDate(@Param("birthDate") LocalDate birthDate);

     @Query("select p.bloodGroup, Count(p) from Patient p group by p.bloodGroup")
    List<Object[]>countEachBloodGroupType();

     @Query(value = "select * from patient",nativeQuery = true)
    List<Patient>findAllPatients();
}