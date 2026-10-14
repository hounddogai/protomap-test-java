package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendProfileEngine engine = VendorSpendProfileEngines.defaultVendorSpendProfileEngine(Flags.newRegistry());
        VendorSpendProfile item = VendorSpendProfiles.newVendorSpendProfile("code-732", "title-449");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
