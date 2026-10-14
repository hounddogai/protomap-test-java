package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalVendorSpendThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalVendorSpendThresholdEngine engine = GlobalVendorSpendThresholdEngines.defaultGlobalVendorSpendThresholdEngine(Flags.newRegistry());
        GlobalVendorSpendThreshold item = GlobalVendorSpendThresholds.newGlobalVendorSpendThreshold("code-12", "label-256");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
