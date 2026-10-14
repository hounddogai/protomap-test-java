package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionSummaryBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        SubmissionSummaryBookingDateRangeRule rule = new SubmissionSummaryBookingDateRangeRule(64, 255);
        SubmissionSummary item = SubmissionSummaries.newSubmissionSummary("x", "y");
        item.setBookingDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
