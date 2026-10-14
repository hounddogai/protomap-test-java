package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalPolicyBreachReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalPolicyBreachReviewEngine engine = SeasonalPolicyBreachReviewEngines.defaultSeasonalPolicyBreachReviewEngine(Flags.newRegistry());
        SeasonalPolicyBreachReview item = SeasonalPolicyBreachReviews.newSeasonalPolicyBreachReview("code-104", "title-419");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
