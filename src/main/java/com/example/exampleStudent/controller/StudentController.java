package com.example.exampleStudent.controller;
import com.example.exampleStudent.dto.StudentRequestDTO;
import com.example.exampleStudent.dto.StudentResponseDTO;
import com.example.exampleStudent.exception.StudentNotFoundException;
import com.example.exampleStudent.mapper.StudentMapper;
import com.example.exampleStudent.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.exampleStudent.entity.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }



    @GetMapping
    public List<StudentResponseDTO> getAllStudents() {

        List<Student> students = studentRepository.findAll();

        List<StudentResponseDTO> response = new ArrayList<>();

        for(Student student : students){
            StudentResponseDTO dto = StudentMapper.toDTO(student);

            response.add(dto);
        }

        return response;
    }

    @GetMapping("/count")
    public long getAllCount(){
        return studentRepository.count();

    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long id){
        Optional<Student> student = studentRepository.findById(id);
        if(student.isEmpty()){
            throw new StudentNotFoundException(
                    "Student not found with id: " + id
            );

        }

        StudentResponseDTO dto = StudentMapper.toDTO(student.get());


        return ResponseEntity.ok(dto);
    }





    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(
            @Valid  @PathVariable Long id, @RequestBody StudentRequestDTO dto) {
        Optional<Student> existingStudent = studentRepository.findById(id);
        if (existingStudent.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Student updatedStudent = existingStudent.get();

        StudentMapper.updateEntity(updatedStudent, dto);

        Student savedStudent = studentRepository.save(updatedStudent);

        StudentResponseDTO response = StudentMapper.toDTO(savedStudent);

        return ResponseEntity.ok(response);
    }



    @PostMapping
    public ResponseEntity<StudentResponseDTO> addStudent(
            @Valid @RequestBody StudentRequestDTO dto){
        Student student = StudentMapper.toEntity(dto);



        Student savedStudent = studentRepository.save(student);

        StudentResponseDTO response =  StudentMapper.toDTO(savedStudent);


        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id ){
        if(!studentRepository.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        studentRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }


    @GetMapping("/admin")
    public String adminPage() {
        return "Welcome Admin!";
    }

    @GetMapping("/students")
    public String studentPage(){
        return "Welcome Student";
    }

}




