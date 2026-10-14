package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredPerformanceObligationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredPerformanceObligationSegmentEngine engine = TieredPerformanceObligationSegmentEngines.defaultTieredPerformanceObligationSegmentEngine(
                Flags.newRegistry());
        TieredPerformanceObligationSegment item = TieredPerformanceObligationSegments.newTieredPerformanceObligationSegment("code-17", "name-137");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
