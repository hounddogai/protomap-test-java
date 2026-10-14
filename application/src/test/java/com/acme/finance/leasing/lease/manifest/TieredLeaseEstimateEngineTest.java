package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLeaseEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredLeaseEstimateEngine engine = TieredLeaseEstimateEngines.defaultTieredLeaseEstimateEngine();
        TieredLeaseEstimate item = TieredLeaseEstimates.newTieredLeaseEstimate("code-386", "title-558");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
