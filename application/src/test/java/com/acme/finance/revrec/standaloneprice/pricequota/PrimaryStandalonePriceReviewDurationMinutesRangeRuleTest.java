package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceReviewDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PrimaryStandalonePriceReviewDurationMinutesRangeRule rule = new PrimaryStandalonePriceReviewDurationMinutesRangeRule(32, 120);
        PrimaryStandalonePriceReview item = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview("x", "y");
        item.setDurationMinutes(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
