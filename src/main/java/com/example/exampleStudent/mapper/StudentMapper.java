package com.example.exampleStudent.mapper;


import com.example.exampleStudent.entity.Student;
import com.example.exampleStudent.dto.StudentResponseDTO;
import com.example.exampleStudent.entity.Student;
import com.example.exampleStudent.dto.StudentResponseDTO;
import com.example.exampleStudent.dto.StudentRequestDTO;


public class StudentMapper {
    public static StudentResponseDTO toDTO(Student student){

        return new StudentResponseDTO(
                student.getId(),
                student.getName(),
                student.getAge()
        );
    }
    public static Student toEntity(StudentRequestDTO dto) {

        Student student = new Student();

        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setEmail(dto.getEmail());

        return student;
    }
    public static void updateEntity(Student student, StudentRequestDTO dto) {

        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setEmail(dto.getEmail());
    }
}


