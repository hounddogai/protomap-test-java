package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionSegmentEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        SubmissionSegmentEntityCodeLengthRule rule = new SubmissionSegmentEntityCodeLengthRule(32);
        SubmissionSegment item = SubmissionSegments.newSubmissionSegment("x", "y");
        item.setEntityCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
