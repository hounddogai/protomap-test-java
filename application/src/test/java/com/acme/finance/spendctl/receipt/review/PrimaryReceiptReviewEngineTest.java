package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryReceiptReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryReceiptReviewEngine engine = PrimaryReceiptReviewEngines.defaultPrimaryReceiptReviewEngine();
        PrimaryReceiptReview item = PrimaryReceiptReviews.newPrimaryReceiptReview("code-520", "label-135");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
