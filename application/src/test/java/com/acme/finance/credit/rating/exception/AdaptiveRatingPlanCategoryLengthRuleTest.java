package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingPlanCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        AdaptiveRatingPlanCategoryLengthRule rule = new AdaptiveRatingPlanCategoryLengthRule(80);
        AdaptiveRatingPlan item = AdaptiveRatingPlans.newAdaptiveRatingPlan("x", "y");
        item.setCategory("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
