package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseBaselineEngine engine = LeaseBaselineEngines.defaultLeaseBaselineEngine();
        LeaseBaseline item = LeaseBaselines.newLeaseBaseline("code-178", "name-997");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
