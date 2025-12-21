package edu.innotech;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class Tests {
    @Test
    void testCorrectAndIncorrectGrades() {

        try {
            MockGradeServer.start();
        } catch (Exception e) {

        }

        Student student = new Student("Viktor");

        student.addGrade(4);
        assertEquals(1, student.getGrades().size());

        assertThrows(RuntimeException.class, () -> student.addGrade(10));

        MockGradeServer.stop();
    }
}
