package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingRuleRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        RatingRuleRatioRangeRule rule = new RatingRuleRatioRangeRule(8.6, 3927.6);
        RatingRule item = RatingRules.newRatingRule("x", "y");
        item.setRatio(3929.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
