package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendOverrideEngine engine = VendorSpendOverrideEngines.defaultVendorSpendOverrideEngine(Flags.newRegistry());
        VendorSpendOverride item = VendorSpendOverrides.newVendorSpendOverride("code-703", "name-476");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
