package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionSegmentAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        SubmissionSegmentAmountRangeRule rule = new SubmissionSegmentAmountRangeRule(4.0, 2854.1);
        SubmissionSegment item = SubmissionSegments.newSubmissionSegment("x", "y");
        item.setAmount(2855.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
