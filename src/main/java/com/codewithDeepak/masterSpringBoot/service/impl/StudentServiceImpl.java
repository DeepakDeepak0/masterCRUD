package com.codewithDeepak.masterSpringBoot.service.impl;

import com.codewithDeepak.masterSpringBoot.dto.AddStudentRequestDto;
import com.codewithDeepak.masterSpringBoot.dto.StudentDto;
import com.codewithDeepak.masterSpringBoot.entity.Student;
import com.codewithDeepak.masterSpringBoot.repository.StudentRepository;
import com.codewithDeepak.masterSpringBoot.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {

        List<Student> students = studentRepository.findAll();
        List<StudentDto> studentDtoList = students.stream()
                .map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail())).collect(Collectors.toList());

        return studentDtoList;
    }

    @Override
    public StudentDto getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id " + id));

        return modelMapper.map(student, StudentDto.class);

    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {

        Student newstudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student student = studentRepository.save(newstudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exists by id " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id " + id));
        modelMapper.map(addStudentRequestDto, student); //it will update the entire fields of student obj

        Student updatedStudent = studentRepository.save(student);
        return modelMapper.map(updatedStudent, StudentDto.class);

    }

    @Override
    public StudentDto updatePartialStudent(Long id, AddStudentRequestDto addStudentRequestDto) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id " + id));

        if(addStudentRequestDto.getEmail()!=null) student.setEmail(addStudentRequestDto.getEmail());
        if(addStudentRequestDto.getName()!=null) student.setName(addStudentRequestDto.getName());

        Student updatedStudent = studentRepository.save(student);

        return modelMapper.map(updatedStudent, StudentDto.class);

    }
}
