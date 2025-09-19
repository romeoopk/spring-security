package com.springsecurity.secure.Controller;

import com.springsecurity.secure.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class HelloController {

    List<Student> students = new ArrayList<>(List.of(
            new Student(1, "hsk", 10),
            new Student(1, "Tahir", 20)
    ));

    @GetMapping("/")
    public String greet(HttpServletRequest request) {
        return "Hello World :: " + request.getSession().getId();
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }

    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/students")
    public void addStudent(@RequestBody Student student) {
        students.add(student);
    }


}
