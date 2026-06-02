package com.example.it211ss8bt4.service;

import com.example.it211ss8bt4.exception.AccessDeniedException;
import com.example.it211ss8bt4.exception.ResourceNotFoundException;
import com.example.it211ss8bt4.model.LessonVideo;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LessonService {

    // Giả lập database
    private static final Map<Long, LessonVideo> lessons = new HashMap<>();
    static {
        lessons.put(105L, new LessonVideo(105L, 1L, "https://video.com/105", false));
        lessons.put(106L, new LessonVideo(106L, 2L, "https://video.com/106", true));
    }

    // Giả lập danh sách khóa học đã mua của user
    private boolean hasPurchased(String user, Long courseId) {
        // Giả sử user "student1" đã mua khóa học 2, chưa mua khóa học 1
        if ("student1".equals(user) && courseId == 2L) return true;
        return false;
    }

    public String watchLesson(Long lessonId, String user) {
        LessonVideo lesson = lessons.get(lessonId);

        if (lesson == null) {
            throw new ResourceNotFoundException("Lesson with ID " + lessonId + " not found.");
        }

        if (!lesson.getIsFree() && !hasPurchased(user, lesson.getCourseId())) {
            throw new AccessDeniedException("You have not purchased this course yet.");
        }

        return lesson.getVideoUrl();
    }
}
