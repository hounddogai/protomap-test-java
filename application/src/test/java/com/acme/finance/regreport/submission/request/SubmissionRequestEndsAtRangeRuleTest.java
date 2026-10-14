package com.acme.finance.regreport.submission.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionRequestEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        SubmissionRequestEndsAtRangeRule rule = new SubmissionRequestEndsAtRangeRule(80, 80);
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("x", "y");
        item.setEndsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
