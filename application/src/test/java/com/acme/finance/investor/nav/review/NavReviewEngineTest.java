package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavReviewEngine engine = NavReviewEngines.defaultNavReviewEngine();
        NavReview item = NavReviews.newNavReview("code-197", "name-175");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
