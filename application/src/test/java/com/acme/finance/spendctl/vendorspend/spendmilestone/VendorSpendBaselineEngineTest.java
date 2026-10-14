package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendBaselineEngine engine = VendorSpendBaselineEngines.defaultVendorSpendBaselineEngine(Flags.newRegistry());
        VendorSpendBaseline item = VendorSpendBaselines.newVendorSpendBaseline("code-178", "label-334");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
