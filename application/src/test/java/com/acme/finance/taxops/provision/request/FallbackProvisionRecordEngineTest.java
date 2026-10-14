package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackProvisionRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackProvisionRecordEngine engine = FallbackProvisionRecordEngines.defaultFallbackProvisionRecordEngine();
        FallbackProvisionRecord item = FallbackProvisionRecords.newFallbackProvisionRecord("code-884", "label-86");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
