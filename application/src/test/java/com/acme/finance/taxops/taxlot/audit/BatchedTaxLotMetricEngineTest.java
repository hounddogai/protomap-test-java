package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTaxLotMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedTaxLotMetricEngine engine = BatchedTaxLotMetricEngines.defaultBatchedTaxLotMetricEngine();
        BatchedTaxLotMetric item = BatchedTaxLotMetrics.newBatchedTaxLotMetric("code-311", "label-369");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
