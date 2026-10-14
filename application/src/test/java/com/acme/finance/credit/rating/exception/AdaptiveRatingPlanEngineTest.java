package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveRatingPlanEngine engine = AdaptiveRatingPlanEngines.defaultAdaptiveRatingPlanEngine();
        AdaptiveRatingPlan item = AdaptiveRatingPlans.newAdaptiveRatingPlan("code-927", "title-562");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
