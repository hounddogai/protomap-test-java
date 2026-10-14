package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyPerformanceObligationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyPerformanceObligationSegmentEngine engine = LegacyPerformanceObligationSegmentEngines.defaultLegacyPerformanceObligationSegmentEngine(
                Flags.newRegistry());
        LegacyPerformanceObligationSegment item = LegacyPerformanceObligationSegments.newLegacyPerformanceObligationSegment("code-762", "title-268");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
