package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveNavReviewLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AdaptiveNavReviewLabelLengthRule rule = new AdaptiveNavReviewLabelLengthRule(16);
        AdaptiveNavReview item = AdaptiveNavReviews.newAdaptiveNavReview("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
