package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceReviewLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PrimaryStandalonePriceReviewLabelLengthRule rule = new PrimaryStandalonePriceReviewLabelLengthRule(255);
        PrimaryStandalonePriceReview item = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
