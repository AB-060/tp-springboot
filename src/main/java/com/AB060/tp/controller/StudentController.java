package com.AB060.tp.controller;

import com.AB060.tp.entity.Student;
import com.AB060.tp.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping
    public List<Student> getAll() { return studentRepository.findAll(); }

    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
    }

    @PostMapping
    public Student create(@RequestBody @Valid Student student) {
        return studentRepository.save(student);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody @Valid Student updated) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found: " + id));
        s.setName(updated.getName());
        s.setEmail(updated.getEmail());
        return studentRepository.save(s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { studentRepository.deleteById(id); }

    @GetMapping("/search")
    public List<Student> search(@RequestParam String name) {
        return studentRepository.findByName(name);
    }

    @GetMapping("/page")
    public Page<Student> paginated(@RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "5") int size) {
        return studentRepository.findAll(PageRequest.of(page, size));
    }
}
