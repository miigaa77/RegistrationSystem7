import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class RegistrationTest {

    Registration reg;

    @BeforeEach
    void setup() {
        reg = new Registration();

        // Хичээлүүдийг нэмэх
        reg.subjectList.add(new Subject("CS101", "Programming", 3));
        reg.subjectList.add(new Subject("MATH101", "Mathematics", 4));

        reg.majorList.add(new Major("SW", "Software"));
        reg.majorList.add(new Major("IT", "Information Technology"));

        Student s1 = new Student("SW001", "SW");
        Student s2 = new Student("IT001", "IT");

        s1.lessons.add(new Lesson(reg.findSubject("CS101"), 90));
        s1.lessons.add(new Lesson(reg.findSubject("MATH101"), 80));
        s2.lessons.add(new Lesson(reg.findSubject("CS101"), 40)); // F дүн

        reg.studentList.add(s1);
        reg.studentList.add(s2);

        reg.calculateAllGPA();
    }

    @Test
    void testFindStudent() {
        Student s = reg.findStudent("SW001");
        assertNotNull(s);
        assertEquals("SW", s.majorCode);
    }

    @Test
    void testFindSubject() {
        Subject sub = reg.findSubject("CS101");
        assertNotNull(sub);
        assertEquals("Programming", sub.name);
    }

    @Test
    void testCalculateGPA() {
        Student s = reg.findStudent("SW001");
        assertEquals(85.0, s.GPA, 0.01);
    }

    @Test
    void testListFStudents() {
        List<String> fStudents = new ArrayList<>();
        for (Student s : reg.studentList) {
            int countF = 0;
            for (Lesson l : s.lessons)
                if (l.score < 50) countF++;
            if (countF > 0) fStudents.add(s.code);
        }
        assertTrue(fStudents.contains("IT001"));
        assertFalse(fStudents.contains("SW001"));
    }

    @Test
    void testStudentsByMajor() {
        List<Student> swStudents = new ArrayList<>();
        for (Student s : reg.studentList)
            if (s.majorCode.equals("SW")) swStudents.add(s);

        assertEquals(1, swStudents.size());
        assertEquals("SW001", swStudents.get(0).code);
    }
}
