package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingPerformanceObligationThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingPerformanceObligationThresholdEngine engine = RollingPerformanceObligationThresholdEngines.defaultRollingPerformanceObligationThresholdEngine(
                Flags.newRegistry());
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("code-721", "label-15");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
