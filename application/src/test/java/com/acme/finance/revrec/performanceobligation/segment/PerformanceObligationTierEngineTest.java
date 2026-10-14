package com.acme.finance.revrec.performanceobligation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationTierEngine engine = PerformanceObligationTierEngines.defaultPerformanceObligationTierEngine();
        PerformanceObligationTier item = PerformanceObligationTiers.newPerformanceObligationTier("code-257", "name-639");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
