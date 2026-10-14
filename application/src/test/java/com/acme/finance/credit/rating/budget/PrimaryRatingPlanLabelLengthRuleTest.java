package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRatingPlanLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PrimaryRatingPlanLabelLengthRule rule = new PrimaryRatingPlanLabelLengthRule(16);
        PrimaryRatingPlan item = PrimaryRatingPlans.newPrimaryRatingPlan("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
