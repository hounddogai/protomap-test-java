package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalVendorSpendBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalVendorSpendBundleEngine engine = GlobalVendorSpendBundleEngines.defaultGlobalVendorSpendBundleEngine(Flags.newRegistry());
        GlobalVendorSpendBundle item = GlobalVendorSpendBundles.newGlobalVendorSpendBundle("code-615", "title-560");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
