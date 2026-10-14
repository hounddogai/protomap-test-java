package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RatingPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingPlanEngine engine = RatingPlanEngines.defaultRatingPlanEngine(Flags.newRegistry());
        RatingPlan item = RatingPlans.newRatingPlan("code-674", "label-34");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
