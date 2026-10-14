package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RatingMilestoneRequiredCodeRule rule = new RatingMilestoneRequiredCodeRule("rating milestone needs a value");
        RatingMilestone item = RatingMilestones.newRatingMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
