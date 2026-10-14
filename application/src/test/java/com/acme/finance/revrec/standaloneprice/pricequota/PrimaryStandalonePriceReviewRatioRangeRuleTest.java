package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceReviewRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        PrimaryStandalonePriceReviewRatioRangeRule rule = new PrimaryStandalonePriceReviewRatioRangeRule(9.9, 391.1);
        PrimaryStandalonePriceReview item = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview("x", "y");
        item.setRatio(392.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
