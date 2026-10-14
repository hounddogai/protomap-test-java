package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStandalonePriceReviewInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        RollingStandalonePriceReviewInterestRateRangeRule rule = new RollingStandalonePriceReviewInterestRateRangeRule(8.4, 1785.1);
        RollingStandalonePriceReview item = RollingStandalonePriceReviews.newRollingStandalonePriceReview("x", "y");
        item.setInterestRate(1786.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
