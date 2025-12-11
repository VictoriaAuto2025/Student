package edu.innotech;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class Tests {
    @Test
    void testConstructorAndGetName() {
        Student student = new Student("Alice");
        assertEquals("Alice", student.getName());
    }

    @Test
    void testSetName() {
        Student student = new Student("Bob");
        student.setName("Jack");
        assertEquals("Jack", student.getName());
    }

    @Test
    void testAddValidGrade() {
        Student student = new Student("Diana");
        student.addGrade(5);
        student.addGrade(4);
        assertEquals(Arrays.asList(5, 4), student.getGrades());
    }
    @Test
    void testAddInvalidGradeThrowsException() {
        Student student = new Student("Eva");
        assertThrows(IllegalArgumentException.class, () -> student.addGrade(1));
        assertThrows(IllegalArgumentException.class, () -> student.addGrade(6));
        assertThrows(IllegalArgumentException.class, () -> student.addGrade(0));
    }
    @Test
    void testGetGradesReturnsCopy_protectsEncapsulation() {
        Student student = new Student("Frank");
        student.addGrade(3);
        student.addGrade(5);
                List<Integer> gradesCopy = student.getGrades();
               gradesCopy.add(2);
                assertEquals(Arrays.asList(3, 5), student.getGrades(),
                "Изменение возвращённого списка не должно влиять на внутреннее состояние");
               assertEquals(2, student.getGrades().size());
    }
    @Test
    void testGetGradesReturnsIndependentList() {
        Student student = new Student("Olga");
        List<Integer> original = student.getGrades();
        original.add(4);
                assertTrue(student.getGrades().isEmpty(),
                "Внутренний список оценок не должен быть изменён через getGrades()");
    }
    @Test
    void testEqualsAndHashCode() {
        Student s1 = new Student("Anna");
        s1.addGrade(5);
        s1.addGrade(4);
        Student s2 = new Student("Anna");
        s2.addGrade(5);
        s2.addGrade(4);
        Student s3 = new Student("Anna");
        s3.addGrade(5);
        assertEquals(s1, s2);
        assertNotEquals(s1, s3);
        assertEquals(s1.hashCode(), s2.hashCode());
        assertNotEquals(s1.hashCode(), s3.hashCode());
    }
    @Test
    void testToString() {
        Student student = new Student("Elena");
        student.addGrade(2);
        String expected = "Student{name=Elena, marks=[2]}";
        assertEquals(expected, student.toString());
    }
    @Test
    void testHashCodeConsistency() {
        Student student = new Student("Ivan");
        int hash1 = student.hashCode();
        int hash2 = student.hashCode();
        assertEquals(hash1, hash2, "hashCode должен быть консистентным при неизменном состоянии");
    }
}



