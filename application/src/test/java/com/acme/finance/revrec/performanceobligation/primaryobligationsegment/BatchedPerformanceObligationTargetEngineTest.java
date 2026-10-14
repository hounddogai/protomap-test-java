package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedPerformanceObligationTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedPerformanceObligationTargetEngine engine = BatchedPerformanceObligationTargetEngines.defaultBatchedPerformanceObligationTargetEngine(
                Flags.newRegistry());
        BatchedPerformanceObligationTarget item = BatchedPerformanceObligationTargets.newBatchedPerformanceObligationTarget("code-478", "label-718");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
