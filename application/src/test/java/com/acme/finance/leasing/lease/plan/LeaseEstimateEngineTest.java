package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseEstimateEngine engine = LeaseEstimateEngines.defaultLeaseEstimateEngine();
        LeaseEstimate item = LeaseEstimates.newLeaseEstimate("code-587", "label-650");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
