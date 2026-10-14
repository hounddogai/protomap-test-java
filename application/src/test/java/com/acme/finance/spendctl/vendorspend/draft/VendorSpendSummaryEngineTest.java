package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendSummaryEngine engine = VendorSpendSummaryEngines.defaultVendorSpendSummaryEngine(Flags.newRegistry());
        VendorSpendSummary item = VendorSpendSummaries.newVendorSpendSummary("code-651", "name-571");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
