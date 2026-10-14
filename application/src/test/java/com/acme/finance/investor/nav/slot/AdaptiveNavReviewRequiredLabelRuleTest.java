package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveNavReviewRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptiveNavReviewRequiredLabelRule rule = new AdaptiveNavReviewRequiredLabelRule("adaptive nav review needs a value");
        AdaptiveNavReview item = AdaptiveNavReviews.newAdaptiveNavReview("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
