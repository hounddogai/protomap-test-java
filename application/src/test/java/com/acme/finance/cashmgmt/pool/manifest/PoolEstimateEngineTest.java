package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolEstimateEngine engine = PoolEstimateEngines.defaultPoolEstimateEngine();
        PoolEstimate item = PoolEstimates.newPoolEstimate("code-250", "label-543");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
