package student;

import static org.junit.Assert.*;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class MarksModuleTest {

    @Test
    public void testTotalMarks() {
        MarksModule marks = new MarksModule(80, 90, 70);
        int expected = 240;
        assertEquals(expected, marks.totalMarks());
    }

    @Test
    public void testAverageMarks() {
        MarksModule marks = new MarksModule(80, 90, 70);
        double expected = 80.0;
        assertEquals(expected, marks.averageMarks(), 0.001);
    }

    @Test
    public void testDisplayMarks() {
        MarksModule marks = new MarksModule(85, 75, 95);
        
        // Capture console output
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        marks.displayMarks();

        String expectedOutput = "Marks → Math:85, Science:75, English:95" + System.lineSeparator();
        assertEquals(expectedOutput, output.toString());
    }
}
