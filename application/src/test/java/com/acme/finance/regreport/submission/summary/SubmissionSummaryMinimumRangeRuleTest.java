package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionSummaryMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        SubmissionSummaryMinimumRangeRule rule = new SubmissionSummaryMinimumRangeRule(9.1, 1501.2);
        SubmissionSummary item = SubmissionSummaries.newSubmissionSummary("x", "y");
        item.setMinimum(1502.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
