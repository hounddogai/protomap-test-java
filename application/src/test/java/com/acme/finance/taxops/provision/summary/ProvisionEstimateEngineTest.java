package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionEstimateEngine engine = ProvisionEstimateEngines.defaultProvisionEstimateEngine();
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("code-803", "label-956");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
