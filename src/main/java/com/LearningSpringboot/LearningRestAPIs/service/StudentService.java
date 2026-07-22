package com.LearningSpringboot.LearningRestAPIs.service;

import com.LearningSpringboot.LearningRestAPIs.dto.AddStudentRequestDto;
import com.LearningSpringboot.LearningRestAPIs.dto.StudentDto;
import java.util.List;
import java.util.Map;

public interface StudentService {
    StudentDto getStudentById(Long id);

    List<StudentDto> getAllStudents();

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updatesStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
