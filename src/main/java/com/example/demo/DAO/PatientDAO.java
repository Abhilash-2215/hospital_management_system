package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.PatientEntity;
import com.example.demo.Repository.PatientRepository;

@Component
public class PatientDAO {

    public final PatientRepository repository;

    public PatientDAO(PatientRepository repository) {
        this.repository = repository;
    }

    public PatientEntity addPatient(PatientEntity patient) {
        return repository.save(patient);
    }

    public List<PatientEntity> getall() {
        return repository.findAll();
    }

    public PatientEntity getbyid(int id) {
        return repository.findById(id).orElse(null);
    }

    public PatientEntity update(int id, PatientEntity patient) {

        PatientEntity old = repository.findById(id).orElseThrow();

        old.setPatient_name(patient.getPatient_name());
        old.setAge(patient.getAge());
        old.setGender(patient.getGender());
        old.setPhone_number(patient.getPhone_number());
        old.setDisease(patient.getDisease());
        old.setDoctor_name(patient.getDoctor_name());
        old.setAdmission_date(patient.getAdmission_date());
        old.setRoom_number(patient.getRoom_number());
        old.setPatient_status(patient.getPatient_status());

        return repository.save(old);
    }

    public void Deletebyid(int id) {
        repository.deleteById(id);
    }

    public List<PatientEntity> getbyDoctor(String doctor) {
    return repository.findByDoctor_Name(doctor);
}

public List<PatientEntity> getbydisease(String disease) {
    return repository.findByDisease(disease);
}

public List<PatientEntity> getbystatus(String status) {
    return repository.findByPatient_Status(status);
}

public List<PatientEntity> getbyAge(int age) {
    return repository.findByAgeGreaterThan(age);
}
}