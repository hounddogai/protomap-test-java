package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingMilestoneGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        RatingMilestoneGraceDaysRangeRule rule = new RatingMilestoneGraceDaysRangeRule(16, 255);
        RatingMilestone item = RatingMilestones.newRatingMilestone("x", "y");
        item.setGraceDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
