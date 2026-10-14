package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCapitalCallReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedCapitalCallReviewEngine engine = BatchedCapitalCallReviewEngines.defaultBatchedCapitalCallReviewEngine();
        BatchedCapitalCallReview item = BatchedCapitalCallReviews.newBatchedCapitalCallReview("code-191", "title-327");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
