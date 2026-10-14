package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PerformanceObligationExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationExceptionEngine engine = PerformanceObligationExceptionEngines.defaultPerformanceObligationExceptionEngine(Flags.newRegistry());
        PerformanceObligationException item = PerformanceObligationExceptions.newPerformanceObligationException("code-888", "label-716");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
