package student;

import static org.junit.Assert.*;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class StudentModuleTest {

    @Test
    public void testGetStudentId() {
        StudentModule student = new StudentModule(101, "Neha");
        assertEquals(101, student.getStudentId());
    }

    @Test
    public void testGetStudentName() {
        StudentModule student = new StudentModule(102, "Ananya");
        assertEquals("Ananya", student.getStudentName());
    }

    @Test
    public void testDisplayStudent() {
        StudentModule student = new StudentModule(103, "Ravi");

        // Capture console output
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        // Call method
        student.displayStudent();

        // Restore original output
        System.setOut(originalOut);

        String expectedOutput = "ID: 103, Name: Ravi" + System.lineSeparator();
        assertEquals(expectedOutput, output.toString());
    }
}
