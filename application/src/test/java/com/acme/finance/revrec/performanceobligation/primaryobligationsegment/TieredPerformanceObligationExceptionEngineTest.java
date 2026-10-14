package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredPerformanceObligationExceptionEngine engine = TieredPerformanceObligationExceptionEngines.defaultTieredPerformanceObligationExceptionEngine();
        TieredPerformanceObligationException item = TieredPerformanceObligationExceptions.newTieredPerformanceObligationException("code-586", "name-891");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
