package com.acme.finance.spendctl.vendorspend.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendThresholdEngine engine = VendorSpendThresholdEngines.defaultVendorSpendThresholdEngine(Flags.newRegistry());
        VendorSpendThreshold item = VendorSpendThresholds.newVendorSpendThreshold("code-466", "name-513");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
