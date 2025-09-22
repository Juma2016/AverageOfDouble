package at.fhj.msd;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AverageDoubleTest {
    @Test
    void testFindAverageDouble() {
        assertEquals(4.0, AverageDouble.findAverageDouble(new double[] {2.0,4.0,6.0}));
    }
}
