package com.example.demo.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.PatientDAO;
import com.example.demo.Model.PatientEntity;

@Service
public class PatientServices {

    public final PatientDAO dao;

    public PatientServices(PatientDAO dao) {
        this.dao = dao;
    }

    public PatientEntity addstudent(PatientEntity patient) {
        return dao.addPatient(patient);
    }

    public List<PatientEntity> getall() {
        return dao.getall();
    }

    public PatientEntity getbyid(int id) {
        return dao.getbyid(id);
    }

    public PatientEntity update(int id, PatientEntity patient) {
        return dao.update(id, patient);
    }

    public void Deletebyid(int id) {
        dao.Deletebyid(id);
    }

    public List<PatientEntity> getbyDoctor(String doctor) {
        return dao.getbyDoctor(doctor);
    }

    public List<PatientEntity> getbydisease(String disease) {
        return dao.getbydisease(disease);
    }

    public List<PatientEntity> getbystatus(String status) {
        return dao.getbystatus(status);
    }

    public List<PatientEntity> getbyAge(int age) {
        return dao.getbyAge(age);
    }
}