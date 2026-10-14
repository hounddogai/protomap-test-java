package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceReviewPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        StandalonePriceReviewPhoneLengthRule rule = new StandalonePriceReviewPhoneLengthRule(64);
        StandalonePriceReview item = StandalonePriceReviews.newStandalonePriceReview("x", "y");
        item.setPhone("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
