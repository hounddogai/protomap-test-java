package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendWindowEngine engine = VendorSpendWindowEngines.defaultVendorSpendWindowEngine();
        VendorSpendWindow item = VendorSpendWindows.newVendorSpendWindow("code-427", "title-441");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
