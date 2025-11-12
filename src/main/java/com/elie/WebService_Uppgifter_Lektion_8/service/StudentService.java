package com.elie.WebService_Uppgifter_Lektion_8.service;

import com.elie.WebService_Uppgifter_Lektion_8.model.Student;
import com.elie.WebService_Uppgifter_Lektion_8.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo) { this.repo = repo; }

    public Optional<Student> getById(Long id) { return repo.findStudentById(id); }

    public Student save(Student student) { return repo.save(student); }

    public List<Student> findAll() { return repo.findAll(); }
    public Student update(Long id, Student newData) {
        return repo.findById(id)
                .map(s -> {
                    s.setFirstName(newData.getFirstName());
                    s.setLastName(newData.getLastName());
                    s.setEmail(newData.getEmail());
                    return repo.save(s);
                })
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

}
