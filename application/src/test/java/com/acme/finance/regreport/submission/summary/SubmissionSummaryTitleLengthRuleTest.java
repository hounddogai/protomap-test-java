package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionSummaryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SubmissionSummaryTitleLengthRule rule = new SubmissionSummaryTitleLengthRule(1000);
        SubmissionSummary item = SubmissionSummaries.newSubmissionSummary("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
