package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.PatientEntity;
import com.example.demo.Services.PatientServices;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class PatientController {

    public final PatientServices service;

    public PatientController(PatientServices service) {
        this.service = service;
    }

    @PostMapping("/patients")
    public PatientEntity addPatient(@RequestBody PatientEntity patient) {
        return service.addstudent(patient);
    }

    @GetMapping("/patients")
    public List<PatientEntity> getall() {
        return service.getall();
    }

    @GetMapping("/patients/{id}")
    public PatientEntity getbyid(@PathVariable int id) {
        return service.getbyid(id);
    }

    @PutMapping("/patients/{id}")
    public PatientEntity update(@PathVariable int id, @RequestBody PatientEntity patient) {
        return service.update(id, patient);
    }

    @DeleteMapping("/patients/{id}")
    public String delete(@PathVariable int id) {
        service.Deletebyid(id);
        return "Patient deleted successfully";
    }

    @GetMapping("/patients/doctor/{doctorName}")
    public List<PatientEntity> getbyDoctor(@PathVariable String doctorName) {
        return service.getbyDoctor(doctorName);
    }

    @GetMapping("/patients/disease/{disease}")
    public List<PatientEntity> getbydisease(@PathVariable String disease) {
        return service.getbydisease(disease);
    }

    @GetMapping("/patients/status/{status}")
    public List<PatientEntity> getbystatus(@PathVariable String status) {
        return service.getbystatus(status);
    }

    @GetMapping("/patients/age/above/{age}")
    public List<PatientEntity> getbyAge(@PathVariable int age) {
        return service.getbyAge(age);
    }
}