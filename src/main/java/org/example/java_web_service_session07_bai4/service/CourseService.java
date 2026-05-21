package org.example.java_web_service_session07_bai4.service;

import org.example.java_web_service_session07_bai4.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    public String findById(Long id){
        throw new ResourceNotFoundException("Không tìm thấy khóa học với id " + id);
    }

}

