package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingPlanWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        RatingPlanWindowDaysRangeRule rule = new RatingPlanWindowDaysRangeRule(32, 120);
        RatingPlan item = RatingPlans.newRatingPlan("x", "y");
        item.setWindowDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
