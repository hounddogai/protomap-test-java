package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStandalonePriceReviewRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        RollingStandalonePriceReviewRateRangeRule rule = new RollingStandalonePriceReviewRateRangeRule(8.2, 1058.7);
        RollingStandalonePriceReview item = RollingStandalonePriceReviews.newRollingStandalonePriceReview("x", "y");
        item.setRate(1060.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
