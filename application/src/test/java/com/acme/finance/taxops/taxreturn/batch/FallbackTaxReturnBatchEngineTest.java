package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTaxReturnBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackTaxReturnBatchEngine engine = FallbackTaxReturnBatchEngines.defaultFallbackTaxReturnBatchEngine();
        FallbackTaxReturnBatch item = FallbackTaxReturnBatches.newFallbackTaxReturnBatch("code-404", "title-600");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
