import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class MAPTestCase {
    @Test
    public void calculateMAP() {
        double systolic = 120;
        double diastolic = 80;
        double mapValue = new MAP().calculateMAP(systolic, diastolic);
        mapValue = Math.round(mapValue * 100.0) / 100.0;
        assertEquals(93.33, mapValue, 0.01);
        boolean actual = 40 < diastolic && diastolic < 150 && 70 < systolic && systolic < 250;
        boolean status = true;

        assertEquals(status, actual);
    }
}
