package vn.edu.eaut.lab11.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import vn.edu.eaut.lab11.model.Course;
import java.util.List;

@Controller
public class CourseController {

    @GetMapping("/courses")
    public String listCourses(Model model) {
        List<Course> courses = List.of(
            new Course("IT3242", "Công nghệ Java", 3),
            new Course("IT1010", "Nhập môn Lập trình", 3),
            new Course("IT2021", "Cấu trúc dữ liệu và giải thuật", 3),
            new Course("IT3030", "Cơ sở dữ liệu", 3),
            new Course("IT4050", "Lập trình Web nâng cao", 3)
        );
        model.addAttribute("courses", courses);
        return "courses";
    }
}