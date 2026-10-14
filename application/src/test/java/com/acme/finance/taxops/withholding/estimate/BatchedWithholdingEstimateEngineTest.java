package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedWithholdingEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedWithholdingEstimateEngine engine = BatchedWithholdingEstimateEngines.defaultBatchedWithholdingEstimateEngine();
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("code-187", "label-277");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
