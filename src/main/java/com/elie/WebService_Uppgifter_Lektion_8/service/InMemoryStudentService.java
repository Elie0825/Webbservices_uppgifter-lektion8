package com.elie.WebService_Uppgifter_Lektion_8.service;

import com.elie.WebService_Uppgifter_Lektion_8.model.Student;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class InMemoryStudentService {

    // trådsäker map för in-memory lagring
    private final Map<Long, Student> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Optional<Student> getById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Student> findAll() {
        return new ArrayList<>(store.values());
    }

    public Student save(Student s) {
        if (s.getId() == null) {
            long id = idGenerator.getAndIncrement();
            s.setId(id);
        }
        store.put(s.getId(), s);
        return s;
    }

    public Student update(Long id, Student data) {
        Student existing = store.get(id);
        if (existing == null) {
            throw new NoSuchElementException("Student not found");
        }
        existing.setFirstName(data.getFirstName());
        existing.setLastName(data.getLastName());
        existing.setEmail(data.getEmail());
        store.put(id, existing);
        return existing;
    }

    public void delete(Long id) {
        store.remove(id);
    }

    public void clear() {
        store.clear();
        idGenerator.set(1);
    }
}
