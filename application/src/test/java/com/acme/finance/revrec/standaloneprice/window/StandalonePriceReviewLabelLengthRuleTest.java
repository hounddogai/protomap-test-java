package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceReviewLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StandalonePriceReviewLabelLengthRule rule = new StandalonePriceReviewLabelLengthRule(1000);
        StandalonePriceReview item = StandalonePriceReviews.newStandalonePriceReview("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
