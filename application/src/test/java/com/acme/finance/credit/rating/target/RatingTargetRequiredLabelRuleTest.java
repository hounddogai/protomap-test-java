package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RatingTargetRequiredLabelRule rule = new RatingTargetRequiredLabelRule("rating target needs a value");
        RatingTarget item = RatingTargets.newRatingTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
