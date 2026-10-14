package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NavSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavSegmentEngine engine = NavSegmentEngines.defaultNavSegmentEngine(Flags.newRegistry());
        NavSegment item = NavSegments.newNavSegment("code-657", "title-579");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
