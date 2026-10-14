package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StandalonePriceReviewCodeLengthRule rule = new StandalonePriceReviewCodeLengthRule(120);
        StandalonePriceReview item = StandalonePriceReviews.newStandalonePriceReview("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
