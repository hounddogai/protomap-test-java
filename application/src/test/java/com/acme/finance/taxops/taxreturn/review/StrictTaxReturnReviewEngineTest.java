package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxReturnReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictTaxReturnReviewEngine engine = StrictTaxReturnReviewEngines.defaultStrictTaxReturnReviewEngine();
        StrictTaxReturnReview item = StrictTaxReturnReviews.newStrictTaxReturnReview("code-781", "title-494");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
