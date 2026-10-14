package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalSubmissionThresholdRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        RegionalSubmissionThresholdRequiredReviewerRule rule = new RegionalSubmissionThresholdRequiredReviewerRule("regional submission threshold needs a value");
        RegionalSubmissionThreshold item = RegionalSubmissionThresholds.newRegionalSubmissionThreshold("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
