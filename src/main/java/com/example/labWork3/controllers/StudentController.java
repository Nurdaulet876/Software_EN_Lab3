package com.example.labWork3.controllers;
import com.example.labWork3.models.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
public class StudentController {
    private List<Student> students = new ArrayList<>();
    private Long id = 1L;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("students", students);
        return "index";
    }

    @GetMapping("/add")
    public String addStudentPage() {
        return "addStudent";
    }

    @PostMapping("/add")
    public String addStudent(@RequestParam String name,
                             @RequestParam String surname,
                             @RequestParam int exam) {

        Student student = new Student();
        student.setId(id++);
        student.setName(name);
        student.setSurname(surname);
        student.setExam(exam);
        student.setMark(student.getGrade(exam));
        students.add(student);

        return "redirect:/";
    }

    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                    student.getSurname().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(student);
            }
        }
        model.addAttribute("students", result);
        return "index";
    }
}
