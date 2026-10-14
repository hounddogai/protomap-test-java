package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SubmissionSegmentCodeLengthRule rule = new SubmissionSegmentCodeLengthRule(64);
        SubmissionSegment item = SubmissionSegments.newSubmissionSegment("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
