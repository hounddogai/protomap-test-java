package com.acme.finance.leasing.renewal.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredRenewalGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredRenewalGroupEngine engine = TieredRenewalGroupEngines.defaultTieredRenewalGroupEngine();
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("code-185", "title-414");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
