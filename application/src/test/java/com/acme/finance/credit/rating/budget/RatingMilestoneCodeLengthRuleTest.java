package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingMilestoneCodeLengthRule rule = new RatingMilestoneCodeLengthRule(255);
        RatingMilestone item = RatingMilestones.newRatingMilestone("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
