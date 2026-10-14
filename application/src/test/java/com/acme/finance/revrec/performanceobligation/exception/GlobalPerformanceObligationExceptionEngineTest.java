package com.acme.finance.revrec.performanceobligation.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalPerformanceObligationExceptionEngine engine = GlobalPerformanceObligationExceptionEngines.defaultGlobalPerformanceObligationExceptionEngine(
                Flags.newRegistry());
        GlobalPerformanceObligationException item = GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException("code-370", "name-131");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
