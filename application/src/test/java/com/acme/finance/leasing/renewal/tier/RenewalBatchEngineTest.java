package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalBatchEngine engine = RenewalBatchEngines.defaultRenewalBatchEngine();
        RenewalBatch item = RenewalBatches.newRenewalBatch("code-68", "name-759");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
