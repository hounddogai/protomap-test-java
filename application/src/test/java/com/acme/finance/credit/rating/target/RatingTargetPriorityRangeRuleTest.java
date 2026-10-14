package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingTargetPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        RatingTargetPriorityRangeRule rule = new RatingTargetPriorityRangeRule(16, 120);
        RatingTarget item = RatingTargets.newRatingTarget("x", "y");
        item.setPriority(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
