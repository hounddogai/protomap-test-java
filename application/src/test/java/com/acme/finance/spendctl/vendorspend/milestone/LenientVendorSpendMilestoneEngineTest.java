package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientVendorSpendMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientVendorSpendMilestoneEngine engine = LenientVendorSpendMilestoneEngines.defaultLenientVendorSpendMilestoneEngine();
        LenientVendorSpendMilestone item = LenientVendorSpendMilestones.newLenientVendorSpendMilestone("code-525", "name-609");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
