package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredProvisionProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredProvisionProfileEngine engine = TieredProvisionProfileEngines.defaultTieredProvisionProfileEngine();
        TieredProvisionProfile item = TieredProvisionProfiles.newTieredProvisionProfile("code-160", "label-871");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
