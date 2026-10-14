package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LimitBreachReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachReviewEngine engine = LimitBreachReviewEngines.defaultLimitBreachReviewEngine(Flags.newRegistry());
        LimitBreachReview item = LimitBreachReviews.newLimitBreachReview("code-728", "label-444");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
