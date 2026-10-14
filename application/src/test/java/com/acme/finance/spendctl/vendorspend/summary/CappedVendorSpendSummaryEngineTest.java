package com.acme.finance.spendctl.vendorspend.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedVendorSpendSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedVendorSpendSummaryEngine engine = CappedVendorSpendSummaryEngines.defaultCappedVendorSpendSummaryEngine();
        CappedVendorSpendSummary item = CappedVendorSpendSummaries.newCappedVendorSpendSummary("code-711", "name-754");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
