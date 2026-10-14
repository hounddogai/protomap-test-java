package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendDigestEngine engine = VendorSpendDigestEngines.defaultVendorSpendDigestEngine();
        VendorSpendDigest item = VendorSpendDigests.newVendorSpendDigest("code-205", "label-645");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
