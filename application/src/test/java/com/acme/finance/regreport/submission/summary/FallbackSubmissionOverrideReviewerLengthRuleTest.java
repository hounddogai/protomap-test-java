package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackSubmissionOverrideReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        FallbackSubmissionOverrideReviewerLengthRule rule = new FallbackSubmissionOverrideReviewerLengthRule(120);
        FallbackSubmissionOverride item = FallbackSubmissionOverrides.newFallbackSubmissionOverride("x", "y");
        item.setReviewer("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
