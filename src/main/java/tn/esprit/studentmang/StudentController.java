package tn.esprit.studentmang;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(3);

    public StudentController() {
        students.put(1L, new Student(1L, "Ben Ali", "Ahmed", "ahmed.benali@esprit.tn", "4eme"));
        students.put(2L, new Student(2L, "Trabelsi", "Sara", "sara.trabelsi@esprit.tn", "3eme"));
        students.put(3L, new Student(3L, "Gharbi", "Youssef", "youssef.gharbi@esprit.tn", "4eme"));
    }

    @GetMapping("/")
    public Map<String, String> home() {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("application", "studentmang");
        body.put("status", "UP");
        body.put("api", "/api/students");
        return body;
    }

    @GetMapping("/api/students")
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    @PostMapping("/api/students")
    public ResponseEntity<Student> create(@RequestBody Student incoming) {
        long id = sequence.incrementAndGet();
        Student created = new Student(
                id,
                incoming.getNom(),
                incoming.getPrenom(),
                incoming.getEmail(),
                incoming.getNiveau());
        students.put(id, created);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
