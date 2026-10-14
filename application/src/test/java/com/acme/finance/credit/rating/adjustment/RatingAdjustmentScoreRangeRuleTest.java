package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingAdjustmentScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        RatingAdjustmentScoreRangeRule rule = new RatingAdjustmentScoreRangeRule(7.2, 4349.9);
        RatingAdjustment item = RatingAdjustments.newRatingAdjustment("x", "y");
        item.setScore(4351.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
