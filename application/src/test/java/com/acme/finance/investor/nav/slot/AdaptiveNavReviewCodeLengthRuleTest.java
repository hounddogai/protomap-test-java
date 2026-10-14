package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveNavReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveNavReviewCodeLengthRule rule = new AdaptiveNavReviewCodeLengthRule(80);
        AdaptiveNavReview item = AdaptiveNavReviews.newAdaptiveNavReview("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
