package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionOverrideEngine engine = DistributionOverrideEngines.defaultDistributionOverrideEngine();
        DistributionOverride item = DistributionOverrides.newDistributionOverride("code-981", "name-817");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
