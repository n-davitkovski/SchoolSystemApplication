package com.schoolsystem.schoolsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

class School{
	public int id;
	public String name;
	public String description;
	public ArrayList<Department> departments;
	public ArrayList<Student> students;
}

class Professor{
	public int id;
	public String name;
	public int salary;
	public int school_id;
	//public int department_id;
}

class Student{
	public int id;
	public String name;
	public int age;
	public int school_id;
	public int department_id;
}

class Department{
	public int id;
	public String name;
	public int school_id;
}

class StudentGrade{
	public int id;
	public int student_id;
	public int grade;
	public int subject_id;
}

class Subject{
	public int id;
	public String name;
	public int department_id;
	public int professor_id;
}

class StudentSubject{
	public int id;
	public int subject_id;
	public int student_id;
}

@RestController
class MainController {

	public ArrayList<Department> departments;
	public ArrayList<Subject> subjects;
	public ArrayList<Student> students;
	public ArrayList<School> schools;
	public ArrayList<Professor> professors;
	public ArrayList<StudentGrade> studentGrades;
	public ArrayList<StudentSubject> studentSubjects;

	public MainController(){
		this.departments = new ArrayList<>();
		this.subjects = new ArrayList<>();
		this.students = new ArrayList<>();
		this.schools = new ArrayList<>();
		this.professors = new ArrayList<>();
		this.studentGrades = new ArrayList<>();
		this.studentSubjects = new ArrayList<>();
	}

	@GetMapping("/schools/{id}")
	public School getSchoolById(@PathVariable int id){
		School school = new School();
		for(int i = 0; i < schools.size(); i++){
			if(schools.get(i).id == id){
				school = schools.get(i);
			}
		}
		for(int i = 0; i < students.size(); i++){
			if(students.get(i).school_id == id){
				school.students.add(students.get(i));
			}
		}
		for(int i = 0; i < departments.size(); i++){
			if(departments.get(i).school_id == id){
				school.departments.add(departments.get(i));
			}
		}
		return school;
	}

	@GetMapping("/professors-by-school/{school_id}")
	public ArrayList<Professor> getProfessorsBySchoolId(@PathVariable int school_id){
		ArrayList<Professor> profs = new ArrayList<>();
		for(int i = 0; i < professors.size(); i++){
			if(professors.get(i).school_id == school_id){
				profs.add(professors.get(i));
			}
		}
		return profs;
	}

	@PostMapping("/add-department")
	public Department addDepartment(@RequestBody Department d, @PathVariable String name){
		for(int i = 0; i < departments.size(); i++){
			if(departments.get(i).name == name){
				departments.add(d);
			}
		}
		return d;
	}

	@PostMapping("/add-subject")
	public Subject addSubject(@RequestBody Subject s){
		subjects.add(s);
		return s;
	}

	@PostMapping("/add-student")
	public Student addStudent(@RequestBody Student st){
		students.add(st);
		return st;
	}

	@PostMapping("/add-professor")
	public Professor addProfessor(@RequestBody Professor p){
		professors.add(p);
		return p;
	}

	@PostMapping("/add-schools")
	public School addSchool(@RequestBody School sh){
		schools.add(sh);
		return sh;
	}

	@GetMapping("/students-by-dept/{dept_id}")
	public ArrayList<Student> allStudentsPartOfDeptId(@PathVariable int dept_id){
		Student student = new Student();
		ArrayList<Student> studentsbydept = new ArrayList<>();
		for(int i = 0; i < students.size(); i++){
			if(students.get(i).department_id == dept_id){
				studentsbydept.add(students.get(i));
			}
		}
		return studentsbydept;
	}

	@GetMapping("/subjects-by-dept/{dept_id}")
	public ArrayList<Subject> allSubjectsWithDeptId(@PathVariable int dept_id){
		Subject subject = new Subject();
		ArrayList<Subject> subjectsByDeptId = new ArrayList<>();
		for(int i = 0; i < subjects.size(); i++){
			if(subjects.get(i).department_id == dept_id){
				subjectsByDeptId.add(subjects.get(i));
			}
		}
		return subjectsByDeptId;
	}

	@GetMapping("/students-by-subject/{subject_id}")
	public ArrayList<Student> getStudentsBySubject(@PathVariable int subject_id){
		ArrayList<Student> studentsBySubjectAndGrade = new ArrayList<>();
		for(int i = 0; i < studentSubjects.size(); i++){
			if(studentSubjects.get(i).subject_id == subject_id){
				for(int j = 0; j < students.size(); j++){
					if(students.get(j).id == studentSubjects.get(i).student_id) {
						studentsBySubjectAndGrade.add(students.get(j));
					}
				}
			}
		}
		return studentsBySubjectAndGrade;
	}

	@GetMapping("/students-by-subject-grade/{subject_id}/{grade}")
	public ArrayList<Student> getStudentsBySubjectGrade(@PathVariable int subject_id, @PathVariable int grade){
		ArrayList<Student> students1 = new ArrayList<>();
		for(int i = 0; i < studentGrades.size(); i++){
			if(studentGrades.get(i).subject_id == subject_id){
				for(int j = 0; j < students.size(); j++){
					if(students.get(i).id == studentGrades.get(i).student_id && studentGrades.get(i).grade > grade){
						students1.add(students.get(j));
					}
				}
			}
		}
		return students1;
	}

	@GetMapping("/grades/{student_id}")
	public ArrayList<StudentGrade> getGradesForAllSubjectsForStudentId(@PathVariable int student_id){
		ArrayList<StudentGrade> studentGradesForSubjects = new ArrayList<>();
		for(int i = 0; i < studentGrades.size(); i++){
			if(student_id == studentGrades.get(i).student_id){
				studentGradesForSubjects.add(studentGrades.get(i));
			}
		}
		return studentGradesForSubjects;
	}

	@GetMapping("/grades/{student_id}/{subject_id}")
	public ArrayList<StudentGrade> getGradesForStudentIdOnSubjectId(@PathVariable int student_id, @PathVariable int subject_id){
		ArrayList<StudentGrade> studentGradesForStudentId = new ArrayList<>();
		for(int i = 0; i < studentGrades.size(); i++) {
			if (studentGrades.get(i).subject_id == subject_id && studentGrades.get(i).student_id == student_id) {
				studentGradesForStudentId.add(studentGrades.get(i));
			}
		}
		return studentGradesForStudentId;
	}

	@PutMapping("/grades/{grade_id}/{grade}")
	public void getGradeWithOwnId(@PathVariable int grade_id,@PathVariable int grade){
		for(int i = 0; i < studentGrades.size(); i++){
			if(studentGrades.get(i).id == grade_id){
				studentGrades.get(i).grade = grade;
			}
		}
	}

	@PutMapping("/professors/{id}/{salary}")
	public void updateProfessorsSalary(@PathVariable int id, @PathVariable int salary){
		for(int i = 0; i < professors.size(); i++){
			if(professors.get(i).id == id){
				professors.get(i).salary = salary;
			}
		}
	}

	@PutMapping("/students/{id}/change-school/{school_id}")
	public void findStudentWithId(@PathVariable int id, @PathVariable int school_id){
		for(int i = 0; i < students.size(); i++){
			if(students.get(i).id == id){
				students.get(i).school_id = school_id;
			}
		}
	}

	@GetMapping("/students-by-professor/{professor_id}")
	public ArrayList<Student> getStudentsByProfessor(@PathVariable int professor_id){
		ArrayList<Student> studentsWithProfessorId = new ArrayList<>();
		for(int i = 0; i < professors.size(); i++){
			if(professors.get(i).id == professor_id){
				for(int j = 0; j < students.size(); j++){
					if(students.get(i).school_id == professors.get(i).school_id){
						studentsWithProfessorId.add(students.get(j));
					}
				}
			}
		}
		return studentsWithProfessorId;
	}

	@SpringBootApplication
	public static class SchoolSystemApplication {

		public static void main(String[] args) {
			SpringApplication.run(SchoolSystemApplication.class, args);
		}

	}
}