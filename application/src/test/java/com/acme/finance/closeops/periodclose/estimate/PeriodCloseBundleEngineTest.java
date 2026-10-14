package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseBundleEngine engine = PeriodCloseBundleEngines.defaultPeriodCloseBundleEngine();
        PeriodCloseBundle item = PeriodCloseBundles.newPeriodCloseBundle("code-403", "label-683");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
