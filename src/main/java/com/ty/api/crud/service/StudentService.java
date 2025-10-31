package com.ty.api.crud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.ty.api.crud.dao.StudentDao;
import com.ty.api.crud.model.Student;
import com.ty.api.crud.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	StudentDao studentDao;

	@Autowired
	StudentRepository studentRepository;

	public String addStudent(Student student) {
		return studentDao.addStudent(student);
	}
	
	public String addStudents(List<Student> list) {
		return studentDao.addStudents(list);
	}

	public Object fetchStudent(int id) {
		Optional<Student> optional = studentDao.fetchStudent(id);
		if (optional.isPresent()) {
			return optional.get();
		} else
			return "no data found";
	}

	public List<Student> fetchAllStudent() {
		List<Student> list = studentDao.fetchAllStudent();
		if (list.isEmpty()) {
			return null;
		} else
			return list;
	}

	public String removeStudent(int id) {
		Optional<Student> os = studentDao.fetchStudent(id);
		if (os.isPresent()) {
			studentRepository.deleteById(id);
			return "data deleted";
		} else
			return "no data found";
	}

	public String removeAllStudent() {
		List<Student> list = studentDao.fetchAllStudent();
		if (list.isEmpty())
			return "no data found";
		else
			studentRepository.deleteAll();
		return "data deleted";
	}

	public String editStudent(Student student) {
		Optional<Student> o = studentDao.fetchStudent(student.getId());
		if (o.isPresent()) {
			studentRepository.save(student);
			return "updated";
		} else
			return "no data found with id " + student.getId();
	}
}
