package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingPlanCodeLengthRule rule = new RatingPlanCodeLengthRule(64);
        RatingPlan item = RatingPlans.newRatingPlan("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
