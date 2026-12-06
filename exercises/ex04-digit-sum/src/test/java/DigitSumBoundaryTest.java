import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DigitSumBoundaryTest {

    @Test
    void minimumIntHasDigitSumOf47() {
        assertEquals(47, DigitSum.digitSum(Integer.MIN_VALUE));
    }

    @Test
    void maximumIntHasDigitSumOf46() {
        assertEquals(46, DigitSum.digitSum(Integer.MAX_VALUE));
    }
}
