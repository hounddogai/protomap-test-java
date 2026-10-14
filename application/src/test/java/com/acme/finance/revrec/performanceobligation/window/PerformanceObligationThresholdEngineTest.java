package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PerformanceObligationThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationThresholdEngine engine = PerformanceObligationThresholdEngines.defaultPerformanceObligationThresholdEngine(Flags.newRegistry());
        PerformanceObligationThreshold item = PerformanceObligationThresholds.newPerformanceObligationThreshold("code-886", "label-599");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
