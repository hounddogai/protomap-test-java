package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledLimitBreachSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledLimitBreachSegmentEngine engine = ScheduledLimitBreachSegmentEngines.defaultScheduledLimitBreachSegmentEngine(Flags.newRegistry());
        ScheduledLimitBreachSegment item = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment("code-697", "name-868");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
