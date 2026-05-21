package org.example.java_web_service_session07_bai4.controller;

import lombok.RequiredArgsConstructor;
import org.example.java_web_service_session07_bai4.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;

    @GetMapping("/{id}")
    public String getCourse(@PathVariable Long id) {

        return courseService.findById(id);
    }
}
