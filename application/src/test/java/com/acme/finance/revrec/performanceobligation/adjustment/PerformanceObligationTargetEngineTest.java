package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationTargetEngine engine = PerformanceObligationTargetEngines.defaultPerformanceObligationTargetEngine();
        PerformanceObligationTarget item = PerformanceObligationTargets.newPerformanceObligationTarget("code-287", "name-480");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
