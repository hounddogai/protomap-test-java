package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PolicyBreachReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachReviewEngine engine = PolicyBreachReviewEngines.defaultPolicyBreachReviewEngine(Flags.newRegistry());
        PolicyBreachReview item = PolicyBreachReviews.newPolicyBreachReview("code-601", "label-786");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
