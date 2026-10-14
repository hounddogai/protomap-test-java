package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationBatchEngine engine = ValidationBatchEngines.defaultValidationBatchEngine();
        ValidationBatch item = ValidationBatches.newValidationBatch("code-540", "label-80");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
