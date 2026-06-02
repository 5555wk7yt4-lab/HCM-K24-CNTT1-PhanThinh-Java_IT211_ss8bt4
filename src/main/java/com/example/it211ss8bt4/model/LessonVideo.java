package com.example.it211ss8bt4.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LessonVideo {
    private Long id;
    private Long courseId;
    private String videoUrl;
    private Boolean isFree;
}
