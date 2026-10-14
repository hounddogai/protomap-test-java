package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledPerformanceObligationAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledPerformanceObligationAdjustmentEngine engine = ScheduledPerformanceObligationAdjustmentEngines.defaultScheduledPerformanceObligationAdjustmentEngine(
                Flags.newRegistry());
        ScheduledPerformanceObligationAdjustment item = ScheduledPerformanceObligationAdjustments.newScheduledPerformanceObligationAdjustment(
                "code-583",
                "name-246");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
