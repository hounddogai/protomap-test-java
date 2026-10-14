package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingAdjustmentCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        RatingAdjustmentCreatedAtRangeRule rule = new RatingAdjustmentCreatedAtRangeRule(1000, 1000);
        RatingAdjustment item = RatingAdjustments.newRatingAdjustment("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
