package com.acme.finance.cashmgmt.cashposition.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionReviewChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        CashPositionReviewChannelLengthRule rule = new CashPositionReviewChannelLengthRule(64);
        CashPositionReview item = CashPositionReviews.newCashPositionReview("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
