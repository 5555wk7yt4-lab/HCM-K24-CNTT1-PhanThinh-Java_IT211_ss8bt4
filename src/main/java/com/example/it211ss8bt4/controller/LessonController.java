package com.example.it211ss8bt4.controller;

import com.example.it211ss8bt4.service.LessonService;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lessons")
@Validated
public class LessonController {

    @Autowired
    private LessonService lessonService;

    @GetMapping("/watch")
    public String watchLesson(
            @RequestHeader("X-User") String user,
            @RequestParam @Min(value = 1, message = "Lesson ID must be at least 1") Long lessonId) {
        return lessonService.watchLesson(lessonId, user);
    }
}
