package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveNavReviewContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        AdaptiveNavReviewContactEmailLengthRule rule = new AdaptiveNavReviewContactEmailLengthRule(16);
        AdaptiveNavReview item = AdaptiveNavReviews.newAdaptiveNavReview("x", "y");
        item.setContactEmail("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
