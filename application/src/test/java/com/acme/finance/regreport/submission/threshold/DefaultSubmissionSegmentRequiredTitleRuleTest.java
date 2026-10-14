package com.acme.finance.regreport.submission.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultSubmissionSegmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DefaultSubmissionSegmentRequiredTitleRule rule = new DefaultSubmissionSegmentRequiredTitleRule("default submission segment needs an entry");
        DefaultSubmissionSegment item = DefaultSubmissionSegments.newDefaultSubmissionSegment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
