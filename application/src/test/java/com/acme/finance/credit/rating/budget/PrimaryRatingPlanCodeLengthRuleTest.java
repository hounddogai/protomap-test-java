package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRatingPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryRatingPlanCodeLengthRule rule = new PrimaryRatingPlanCodeLengthRule(80);
        PrimaryRatingPlan item = PrimaryRatingPlans.newPrimaryRatingPlan("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
