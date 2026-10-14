package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredVendorSpendMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredVendorSpendMilestoneEngine engine = TieredVendorSpendMilestoneEngines.defaultTieredVendorSpendMilestoneEngine();
        TieredVendorSpendMilestone item = TieredVendorSpendMilestones.newTieredVendorSpendMilestone("code-95", "label-468");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
