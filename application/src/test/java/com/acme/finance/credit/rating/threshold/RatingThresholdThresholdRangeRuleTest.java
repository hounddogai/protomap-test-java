package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingThresholdThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        RatingThresholdThresholdRangeRule rule = new RatingThresholdThresholdRangeRule(7.9, 2926.2);
        RatingThreshold item = RatingThresholds.newRatingThreshold("x", "y");
        item.setThreshold(2927.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
