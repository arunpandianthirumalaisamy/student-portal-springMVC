package com.example.portal.controller;

import com.example.portal.model.Student;
import com.example.portal.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public ModelAndView list() {
        ModelAndView mav = new ModelAndView("students");
        mav.addObject("students", service.getAll());
        return mav;
    }

    @GetMapping("/search")
    public String search(@RequestParam String name, Model model) {
        model.addAttribute("students", service.search(name));
        return "students";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("courses", service.getCourses());
        return "student-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Student student = service.getById(id);
        if (student == null) {
            return "redirect:/students";
        }
        model.addAttribute("student", student);
        model.addAttribute("courses", service.getCourses());
        return "student-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("student") Student student,
                       BindingResult result,
                       Model model) {
        if (result.hasErrors()) {
            model.addAttribute("courses", service.getCourses());
            return "student-form";
        }
        service.save(student);
        return "redirect:/students";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        Student student = service.getById(id);
        if (student == null) {
            return "redirect:/students";
        }
        model.addAttribute("student", student);
        return "student-details";
    }

    // GET delete only to keep the first project simple; use POST/DELETE in real apps
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/students";
    }
}
