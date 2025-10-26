import java.io.*;
import java.util.*;

class Subject {
    String code, name;
    float credit;

    Subject(String code, String name, float credit) {
        this.code = code;
        this.name = name;
        this.credit = credit;
    }

    public String toString() {
        return code + " - " + name + " (" + credit + " кредит)";
    }
}

class Major {
    String code, name;

    Major(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String toString() {
        return code + " - " + name;
    }
}

class Lesson {
    Subject subject;
    int score;

    Lesson(Subject subject, int score) {
        this.subject = subject;
        this.score = score;
    }

    public String toString() {
        return subject.code + " - " + subject.name + " : " + score;
    }
}

class Student {
    String code, majorCode;
    LinkedList<Lesson> lessons;
    float GPA;

    Student(String code, String majorCode) {
        this.code = code;
        this.majorCode = majorCode;
        this.lessons = new LinkedList<>();
        this.GPA = 0;
    }

    void calculateGPA() {
        if (lessons.isEmpty()) {
            GPA = 0;
            return;
        }
        float total = 0;
        for (Lesson l : lessons) total += l.score;
        GPA = total / lessons.size();
    }

    public String toString() {
        return code + " | Мэргэжил: " + majorCode + " | GPA: " + String.format("%.2f", GPA);
    }
}

class Registration {
    ArrayList<Student> studentList;
    ArrayList<Subject> subjectList;
    ArrayList<Major> majorList;

    public Registration() {
        studentList = new ArrayList<>();
        subjectList = new ArrayList<>();
        majorList = new ArrayList<>();
    }

    void loadSubjects() {
        try (BufferedReader br = new BufferedReader(new FileReader("Subjects.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("/");
                if (p.length == 3)
                    subjectList.add(new Subject(p[0], p[1], Float.parseFloat(p[2])));
            }
        } catch (IOException e) {
            System.out.println("subjects.txt уншихад алдаа: " + e.getMessage());
        }
    }

    void loadMajors() {
        try (BufferedReader br = new BufferedReader(new FileReader("Professions.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("/");
                if (p.length == 2) majorList.add(new Major(p[0], p[1]));
            }
        } catch (IOException e) {
            System.out.println("Professions.txt уншихад алдаа: " + e.getMessage());
        }
    }

    void loadExams() {
        try (BufferedReader br = new BufferedReader(new FileReader("Exams.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("/");
                if (p.length == 3) {
                    String stuCode = p[0];
                    String subCode = p[1];
                    int score = Integer.parseInt(p[2]);
                    Student s = findStudent(stuCode);
                    Subject sub = findSubject(subCode);
                    if (s != null && sub != null) s.lessons.add(new Lesson(sub, score));
                }
            }
        } catch (IOException e) {
            System.out.println("Exams.txt уншихад алдаа: " + e.getMessage());
        }
    }

    void calculateAllGPA() {
        for (Student s : studentList) s.calculateGPA();
    }

    Student findStudent(String code) {
        for (Student s : studentList)
            if (s.code.equals(code)) return s;
        return null;
    }

    Subject findSubject(String code) {
        for (Subject s : subjectList)
            if (s.code.equals(code)) return s;
        return null;
    }

    void listAllSubjects() {
        subjectList.forEach(System.out::println);
    }

    void listAllMajors() {
        majorList.forEach(System.out::println);
    }

    void listAllStudents() {
        studentList.forEach(System.out::println);
    }

    void listFStudents() {
        System.out.println("3-с дээш хичээлд F авсан оюутнууд:");
        for (Student s : studentList) {
            int countF = 0;
            for (Lesson l : s.lessons)
                if (l.score < 50) countF++;
            if (countF > 3) System.out.println(s.code);
        }
    }

    void listStudentsBySubject(String subjectCode) {
        System.out.println(subjectCode + " хичээлийн дүнгийн жагсаалт:");
        for (Student s : studentList) {
            for (Lesson l : s.lessons) {
                if (l.subject.code.equals(subjectCode))
                    System.out.println(s.code + " : " + l.score);
            }
        }
    }

    void listStudentsByMajor(String majorCode) {
        System.out.println(majorCode + " мэргэжлийн оюутнуудын дүнгийн жагсаалт:");
        for (Student s : studentList) {
            if (s.majorCode.equals(majorCode)) System.out.println(s);
        }
    }
}

public class RegistrationSystem {
    public static void main(String[] args) {
        Registration reg = new Registration();
        reg.loadSubjects();
        reg.loadMajors();

        reg.studentList.add(new Student("SW001", "SW"));
        reg.studentList.add(new Student("SW002", "SW"));
        reg.studentList.add(new Student("ENG001", "ENG"));
        reg.studentList.add(new Student("IT001", "IT"));

        reg.loadExams();
        reg.calculateAllGPA();

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Хичээлүүд");
            System.out.println("2. Мэргэжлүүд");
            System.out.println("3. Оюутнууд");
            System.out.println("4. 3-с дээш F авсан оюутнууд");
            System.out.println("5. Хичээлээр оюутнуудын дүн");
            System.out.println("6. Мэргэжлээр оюутнуудын дүн");
            System.out.println("0. Гарах");
            System.out.print("Сонголт: ");
            String c = sc.nextLine();
            switch (c) {
                case "1":
                    reg.listAllSubjects();
                    break;
                case "2":
                    reg.listAllMajors();
                    break;
                case "3":
                    reg.listAllStudents();
                    break;
                case "4":
                    reg.listFStudents();
                    break;
                case "5":
                    System.out.print("Хичээлийн код оруулна уу: ");
                    reg.listStudentsBySubject(sc.nextLine());
                    break;
                case "6":
                    System.out.print("Мэргэжлийн код оруулна уу: ");
                    reg.listStudentsByMajor(sc.nextLine());
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Буруу сонголт");
                    break;
            }
        }
    }
}
