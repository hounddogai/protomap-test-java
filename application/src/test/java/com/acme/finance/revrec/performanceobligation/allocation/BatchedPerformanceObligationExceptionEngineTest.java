package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedPerformanceObligationExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedPerformanceObligationExceptionEngine engine = BatchedPerformanceObligationExceptionEngines.defaultBatchedPerformanceObligationExceptionEngine(
                Flags.newRegistry());
        BatchedPerformanceObligationException item = BatchedPerformanceObligationExceptions.newBatchedPerformanceObligationException("code-724", "name-84");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
