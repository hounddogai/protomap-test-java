package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingPlanRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        RatingPlanRevisionRangeRule rule = new RatingPlanRevisionRangeRule(1000, 1000);
        RatingPlan item = RatingPlans.newRatingPlan("x", "y");
        item.setRevision(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
