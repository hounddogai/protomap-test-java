package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionSummaryGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        SubmissionSummaryGraceDaysRangeRule rule = new SubmissionSummaryGraceDaysRangeRule(16, 3600);
        SubmissionSummary item = SubmissionSummaries.newSubmissionSummary("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
