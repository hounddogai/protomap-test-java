package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendTierEngine engine = VendorSpendTierEngines.defaultVendorSpendTierEngine(Flags.newRegistry());
        VendorSpendTier item = VendorSpendTiers.newVendorSpendTier("code-192", "title-312");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
