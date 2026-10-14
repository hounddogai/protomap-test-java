package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionSegmentChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        SubmissionSegmentChannelLengthRule rule = new SubmissionSegmentChannelLengthRule(255);
        SubmissionSegment item = SubmissionSegments.newSubmissionSegment("x", "y");
        item.setChannel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
