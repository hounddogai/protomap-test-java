package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachReviewChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        LimitBreachReviewChannelLengthRule rule = new LimitBreachReviewChannelLengthRule(32);
        LimitBreachReview item = LimitBreachReviews.newLimitBreachReview("x", "y");
        item.setChannel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
