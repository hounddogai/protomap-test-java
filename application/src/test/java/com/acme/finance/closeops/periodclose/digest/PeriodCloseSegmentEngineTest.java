package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodCloseSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseSegmentEngine engine = PeriodCloseSegmentEngines.defaultPeriodCloseSegmentEngine(Flags.newRegistry());
        PeriodCloseSegment item = PeriodCloseSegments.newPeriodCloseSegment("code-217", "title-587");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
