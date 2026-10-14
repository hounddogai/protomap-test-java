package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedReconciliationForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedReconciliationForecastEngine engine = BatchedReconciliationForecastEngines.defaultBatchedReconciliationForecastEngine(Flags.newRegistry());
        BatchedReconciliationForecast item = BatchedReconciliationForecasts.newBatchedReconciliationForecast("code-688", "label-779");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
