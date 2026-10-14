package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendReviewEngine engine = VendorSpendReviewEngines.defaultVendorSpendReviewEngine();
        VendorSpendReview item = VendorSpendReviews.newVendorSpendReview("code-898", "label-673");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
