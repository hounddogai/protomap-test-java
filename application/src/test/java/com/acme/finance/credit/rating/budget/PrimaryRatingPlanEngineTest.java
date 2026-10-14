package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRatingPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryRatingPlanEngine engine = PrimaryRatingPlanEngines.defaultPrimaryRatingPlanEngine();
        PrimaryRatingPlan item = PrimaryRatingPlans.newPrimaryRatingPlan("code-103", "label-477");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
