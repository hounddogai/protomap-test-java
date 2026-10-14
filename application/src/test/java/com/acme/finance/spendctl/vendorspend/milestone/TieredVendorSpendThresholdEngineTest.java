package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredVendorSpendThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredVendorSpendThresholdEngine engine = TieredVendorSpendThresholdEngines.defaultTieredVendorSpendThresholdEngine();
        TieredVendorSpendThreshold item = TieredVendorSpendThresholds.newTieredVendorSpendThreshold("code-579", "name-729");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
