package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallReviewTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CapitalCallReviewTitleLengthRule rule = new CapitalCallReviewTitleLengthRule(80);
        CapitalCallReview item = CapitalCallReviews.newCapitalCallReview("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
