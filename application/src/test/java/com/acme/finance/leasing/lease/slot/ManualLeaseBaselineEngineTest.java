package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLeaseBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualLeaseBaselineEngine engine = ManualLeaseBaselineEngines.defaultManualLeaseBaselineEngine();
        ManualLeaseBaseline item = ManualLeaseBaselines.newManualLeaseBaseline("code-38", "name-318");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
