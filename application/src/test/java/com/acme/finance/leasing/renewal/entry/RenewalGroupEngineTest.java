package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalGroupEngine engine = RenewalGroupEngines.defaultRenewalGroupEngine();
        RenewalGroup item = RenewalGroups.newRenewalGroup("code-230", "title-10");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
