package student;

import static org.junit.Assert.*;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class ResultModuleTest {

    @Test
    public void testCalculateGrade_APlus() {
        ResultModule result = new ResultModule();
        assertEquals("A+", result.calculateGrade(95));
    }

    @Test
    public void testCalculateGrade_A() {
        ResultModule result = new ResultModule();
        assertEquals("A", result.calculateGrade(80));
    }

    @Test
    public void testCalculateGrade_B() {
        ResultModule result = new ResultModule();
        assertEquals("B", result.calculateGrade(65));
    }

    @Test
    public void testCalculateGrade_C() {
        ResultModule result = new ResultModule();
        assertEquals("C", result.calculateGrade(55));
    }

    @Test
    public void testCalculateGrade_Fail() {
        ResultModule result = new ResultModule();
        assertEquals("Fail", result.calculateGrade(45));
    }

    @Test
    public void testDisplayResult() {
        // Create student and marks objects
        StudentModule student = new StudentModule(101, "Neha");
        MarksModule marks = new MarksModule(80, 90, 70);
        ResultModule result = new ResultModule();

        // Capture console output
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        // Call method
        result.displayResult(student, marks);

        // Restore output
        System.setOut(originalOut);

        // Prepare expected output
        double avg = marks.averageMarks();
        String grade = result.calculateGrade(avg);
        String expectedOutput = "\n--- Final Result ---" + System.lineSeparator()
                + "ID: 101, Name: Neha" + System.lineSeparator()
                + "Marks → Math:80, Science:90, English:70" + System.lineSeparator()
                + "Average: " + avg + ", Grade: " + grade + System.lineSeparator();

        assertEquals(expectedOutput, output.toString());
    }
}
