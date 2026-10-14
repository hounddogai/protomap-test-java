package com.acme.finance.cashmgmt.cashposition.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionReviewTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CashPositionReviewTitleLengthRule rule = new CashPositionReviewTitleLengthRule(255);
        CashPositionReview item = CashPositionReviews.newCashPositionReview("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
