package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingPlanGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        AdaptiveRatingPlanGlAccountLengthRule rule = new AdaptiveRatingPlanGlAccountLengthRule(3600);
        AdaptiveRatingPlan item = AdaptiveRatingPlans.newAdaptiveRatingPlan("x", "y");
        item.setGlAccount("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
