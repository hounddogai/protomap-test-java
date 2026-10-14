package com.acme.finance.cashmgmt.sweep.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepReviewEngine engine = SweepReviewEngines.defaultSweepReviewEngine();
        SweepReview item = SweepReviews.newSweepReview("code-941", "title-866");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
