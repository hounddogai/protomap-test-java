package com.acme.finance.taxops.provision.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionTierEngine engine = ProvisionTierEngines.defaultProvisionTierEngine();
        ProvisionTier item = ProvisionTiers.newProvisionTier("code-755", "title-976");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
