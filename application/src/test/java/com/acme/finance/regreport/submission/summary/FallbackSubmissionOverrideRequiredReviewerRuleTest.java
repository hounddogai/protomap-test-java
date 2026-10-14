package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackSubmissionOverrideRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        FallbackSubmissionOverrideRequiredReviewerRule rule = new FallbackSubmissionOverrideRequiredReviewerRule("fallback submission override needs this field");
        FallbackSubmissionOverride item = FallbackSubmissionOverrides.newFallbackSubmissionOverride("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
