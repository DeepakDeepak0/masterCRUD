package com.codewithDeepak.masterSpringBoot.controllers;

import com.codewithDeepak.masterSpringBoot.dto.AddStudentRequestDto;
import com.codewithDeepak.masterSpringBoot.dto.StudentDto;
import com.codewithDeepak.masterSpringBoot.entity.Student;
import com.codewithDeepak.masterSpringBoot.repository.StudentRepository;
import com.codewithDeepak.masterSpringBoot.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;


    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudents(){

        return ResponseEntity.status(200).body(studentService.getAllStudents());
        //return ResponseEntity.ok(studentService.getAllStudents());
       // return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable(value = "id") Long studentId){

        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(studentId));
        //return studentService.getStudentById(studentId);
    }

//    @GetMapping("/param")
//    public ResponseEntity<StudentDto> getStudentById(@RequestParam(value = "id",required = false,defaultValue = "2") Long studentId){
//
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(studentId));
//        //return studentService.getStudentById(studentId);
//    }

    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){

        studentService.deleteStudentById(id);

        //return  ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        return  ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        //return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudentRequestDto){

        return ResponseEntity.status(HttpStatus.OK).body(studentService.updateStudent(id,addStudentRequestDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudentRequestDto){

        return ResponseEntity.status(HttpStatus.OK).body(studentService.updatePartialStudent(id,addStudentRequestDto));
    }

}
