package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackVendorSpendSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackVendorSpendSegmentEngine engine = FallbackVendorSpendSegmentEngines.defaultFallbackVendorSpendSegmentEngine();
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("code-644", "label-713");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
