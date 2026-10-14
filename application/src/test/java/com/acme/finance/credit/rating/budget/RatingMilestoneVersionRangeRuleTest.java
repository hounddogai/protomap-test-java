package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingMilestoneVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        RatingMilestoneVersionRangeRule rule = new RatingMilestoneVersionRangeRule(64, 120);
        RatingMilestone item = RatingMilestones.newRatingMilestone("x", "y");
        item.setVersion(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
