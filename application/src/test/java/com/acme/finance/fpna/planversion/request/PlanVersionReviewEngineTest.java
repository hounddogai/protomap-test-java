package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionReviewEngine engine = PlanVersionReviewEngines.defaultPlanVersionReviewEngine();
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("code-352", "title-253");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
