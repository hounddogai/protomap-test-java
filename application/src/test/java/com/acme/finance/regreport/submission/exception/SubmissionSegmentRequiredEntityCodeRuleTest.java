package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionSegmentRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        SubmissionSegmentRequiredEntityCodeRule rule = new SubmissionSegmentRequiredEntityCodeRule("submission segment needs an entry");
        SubmissionSegment item = SubmissionSegments.newSubmissionSegment("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
