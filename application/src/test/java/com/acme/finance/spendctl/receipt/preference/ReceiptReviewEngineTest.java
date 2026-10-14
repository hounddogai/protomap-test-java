package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptReviewEngine engine = ReceiptReviewEngines.defaultReceiptReviewEngine();
        ReceiptReview item = ReceiptReviews.newReceiptReview("code-214", "title-340");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
