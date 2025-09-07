package com.codewithDeepak.masterSpringBoot.repository;

import com.codewithDeepak.masterSpringBoot.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

}
