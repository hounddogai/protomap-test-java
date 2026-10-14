package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveSubmissionWindowRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        AdaptiveSubmissionWindowRequiredReviewerRule rule = new AdaptiveSubmissionWindowRequiredReviewerRule("adaptive submission window needs an entry");
        AdaptiveSubmissionWindow item = AdaptiveSubmissionWindows.newAdaptiveSubmissionWindow("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
