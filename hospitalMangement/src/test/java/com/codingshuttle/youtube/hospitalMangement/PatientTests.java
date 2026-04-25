package com.codingshuttle.youtube.hospitalMangement;

import com.codingshuttle.youtube.hospitalMangement.entity.Patient;
import com.codingshuttle.youtube.hospitalMangement.entity.type.BloodGroup;
import com.codingshuttle.youtube.hospitalMangement.repository.PatientRepository;
import com.codingshuttle.youtube.hospitalMangement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository() {
        List<Patient> patientList = patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods() {
        // You can use either service or repository
      //  Patient patient = patientService.getPatientById(1L);

      //  Patient patient = patientRepository.findByName("vedika sahu");
      //  System.out.println(patient);

       // List<Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(2000,2,25),"karan@gmail.com");
      //  for(Patient patient : patientList) {
       //     System.out.println(patient);
       // }

//        List<Patient>patientList = patientRepository.findByBirthDateBetween(LocalDate.of(1998,3,10),LocalDate.of(2001,7,22));
//        for(Patient patient: patientList){
//            System.out.println(patient);
////        }
//        List<Patient>patientList = patientRepository.findByNameContaining("an");
//        for(Patient patient:patientList ){
//            System.out.println(patient);
//        }
//        List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroup.A_NEGATIVE);
//      for(Patient patient : patientList){
//          System.out.println(patient);
//      }
//     List<Patient>patientList = patientRepository.findByBornAfterDate(LocalDate.of(1998,3,10));
//      for(Patient patient: patientList){
//          System.out.println(patient);
//        }
//     List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();
//   for(Object[] objects :bloodGroupList){
//      System.out.println(objects[0] + " " +objects[1]);
//   }
        List<Patient>patientList = patientRepository.findAllPatients();
      for(Patient patient: patientList){
          System.out.println(patient);
        }
    }
}
