package com.codewithDeepak.masterSpringBoot.service;

import com.codewithDeepak.masterSpringBoot.dto.AddStudentRequestDto;
import com.codewithDeepak.masterSpringBoot.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, AddStudentRequestDto addStudentRequestDto);
}
