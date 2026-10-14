package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingStandalonePriceReviewFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        RollingStandalonePriceReviewFiscalPeriodLengthRule rule = new RollingStandalonePriceReviewFiscalPeriodLengthRule(16);
        RollingStandalonePriceReview item = RollingStandalonePriceReviews.newRollingStandalonePriceReview("x", "y");
        item.setFiscalPeriod("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
