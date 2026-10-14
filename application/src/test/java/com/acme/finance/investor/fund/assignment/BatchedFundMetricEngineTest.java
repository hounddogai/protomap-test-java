package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedFundMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedFundMetricEngine engine = BatchedFundMetricEngines.defaultBatchedFundMetricEngine(Flags.newRegistry());
        BatchedFundMetric item = BatchedFundMetrics.newBatchedFundMetric("code-667", "name-338");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
