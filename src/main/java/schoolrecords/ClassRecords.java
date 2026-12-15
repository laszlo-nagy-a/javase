package schoolrecords;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ClassRecords {

    private List<Student> students = new ArrayList<>();

    private String className;

    private Random random;

    public ClassRecords(String className, Random random) {
        validateName(className);
        this.className = className;
        this.random = random;
    }

    public String getClassName() {
        return className;
    }

    public boolean addStudent(String studentName) {
        validateName(studentName);
        for (Student student : students) {
            if (student.getName().equals(studentName)) {
                return false;
            }
        }
        Student student = new Student(studentName);
        return students.add(student);
    }

    public boolean removeStudent(String studentName) {
        validateName(studentName);
        Student foundStudent = null;
        for (Student student : students) {
            if (student.getName().equals(studentName)) {
                foundStudent = student;
            }
        }
        return students.remove(foundStudent);
    }

    public double calculateClassAverageBySubject(String subjectName) {
        validateName(subjectName);
        double average = 0.0;
        int count = 0;

        for (Student student : students) {
            double studentAverage = student.calculateSubjectAverage(subjectName);
            if (studentAverage != 0) {
                average += studentAverage;
                count++;
            }
        }

        average = average / count;
        return Math.round(average * 100) / 100.0;
    }

    public Student findStudentByName(String studentName) {
        validateName(studentName);
        if (students.isEmpty()) {
            throw new IllegalArgumentException("No students to search!");
        }

        for (Student student : students) {
            if (student.getName().equals(studentName)) {
                return student;
            }
        }

        throw new IllegalArgumentException("Not student found with name:  " + studentName);
    }

    public Student repetition() {
        if (students.isEmpty()) {
            throw new IllegalArgumentException("No students to select for repetition!");
        }

        int index = random.nextInt(students.size());
        return students.get(index);
    }

    public List<SubjectResult> listSubjectResults(String subjectName) {
        validateName(subjectName);
        List<SubjectResult> results = new ArrayList<>();
        for (Student student : students) {
            double studentAverageBySubject = student.calculateSubjectAverage(subjectName);
            if(studentAverageBySubject > 0) {
                SubjectResult subjectResult = new SubjectResult(student.getName(), studentAverageBySubject);
                results.add(subjectResult);
            }
        }
        return results;
    }

    public String listStudentNames() {
        StringBuilder studentNames = new StringBuilder();
        for(Student student : students) {
            studentNames.append(student.getName());
            if(!student.equals(students.getLast())) {
                studentNames.append(", ");
            }
        }

        return studentNames.toString();
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty!");
        }
    }
}
