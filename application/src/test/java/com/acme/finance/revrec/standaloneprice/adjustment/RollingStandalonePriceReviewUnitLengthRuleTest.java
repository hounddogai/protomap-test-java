package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingStandalonePriceReviewUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        RollingStandalonePriceReviewUnitLengthRule rule = new RollingStandalonePriceReviewUnitLengthRule(80);
        RollingStandalonePriceReview item = RollingStandalonePriceReviews.newRollingStandalonePriceReview("x", "y");
        item.setUnit("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
