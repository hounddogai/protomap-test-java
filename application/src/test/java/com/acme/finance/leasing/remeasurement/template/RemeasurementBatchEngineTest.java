package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementBatchEngine engine = RemeasurementBatchEngines.defaultRemeasurementBatchEngine();
        RemeasurementBatch item = RemeasurementBatches.newRemeasurementBatch("code-193", "name-244");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
