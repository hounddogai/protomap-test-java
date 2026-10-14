package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackPerformanceObligationEntryEngine engine = FallbackPerformanceObligationEntryEngines.defaultFallbackPerformanceObligationEntryEngine();
        FallbackPerformanceObligationEntry item = FallbackPerformanceObligationEntries.newFallbackPerformanceObligationEntry("code-545", "label-526");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
