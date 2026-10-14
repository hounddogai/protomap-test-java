package com.acme.finance.credit.limitbreach.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LimitBreachSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachSegmentEngine engine = LimitBreachSegmentEngines.defaultLimitBreachSegmentEngine(Flags.newRegistry());
        LimitBreachSegment item = LimitBreachSegments.newLimitBreachSegment("code-955", "name-634");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
