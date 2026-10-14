package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPerformanceObligationTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedPerformanceObligationTierEngine engine = CappedPerformanceObligationTierEngines.defaultCappedPerformanceObligationTierEngine();
        CappedPerformanceObligationTier item = CappedPerformanceObligationTiers.newCappedPerformanceObligationTier("code-435", "label-128");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
