package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedRenewalGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedRenewalGroupEngine engine = BatchedRenewalGroupEngines.defaultBatchedRenewalGroupEngine();
        BatchedRenewalGroup item = BatchedRenewalGroups.newBatchedRenewalGroup("code-42", "name-776");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
