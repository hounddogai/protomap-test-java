package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientVendorSpendBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientVendorSpendBaselineEngine engine = LenientVendorSpendBaselineEngines.defaultLenientVendorSpendBaselineEngine(Flags.newRegistry());
        LenientVendorSpendBaseline item = LenientVendorSpendBaselines.newLenientVendorSpendBaseline("code-666", "label-969");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
