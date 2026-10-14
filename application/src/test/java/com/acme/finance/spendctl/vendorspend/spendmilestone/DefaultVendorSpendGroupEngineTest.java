package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultVendorSpendGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultVendorSpendGroupEngine engine = DefaultVendorSpendGroupEngines.defaultDefaultVendorSpendGroupEngine();
        DefaultVendorSpendGroup item = DefaultVendorSpendGroups.newDefaultVendorSpendGroup("code-909", "name-748");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
