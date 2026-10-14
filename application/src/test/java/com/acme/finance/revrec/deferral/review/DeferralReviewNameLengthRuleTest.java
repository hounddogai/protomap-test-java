package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralReviewNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DeferralReviewNameLengthRule rule = new DeferralReviewNameLengthRule(16);
        DeferralReview item = DeferralReviews.newDeferralReview("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
