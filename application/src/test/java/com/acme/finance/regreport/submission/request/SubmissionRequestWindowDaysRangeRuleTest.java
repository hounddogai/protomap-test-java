package com.acme.finance.regreport.submission.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionRequestWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        SubmissionRequestWindowDaysRangeRule rule = new SubmissionRequestWindowDaysRangeRule(32, 3600);
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("x", "y");
        item.setWindowDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
