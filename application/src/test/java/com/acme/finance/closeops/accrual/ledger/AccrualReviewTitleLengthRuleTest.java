package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualReviewTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AccrualReviewTitleLengthRule rule = new AccrualReviewTitleLengthRule(1000);
        AccrualReview item = AccrualReviews.newAccrualReview("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
