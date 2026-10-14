package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingThresholdRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        RatingThresholdRevisionRangeRule rule = new RatingThresholdRevisionRangeRule(80, 120);
        RatingThreshold item = RatingThresholds.newRatingThreshold("x", "y");
        item.setRevision(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
