package com.acme.finance.regreport.submission.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultSubmissionSegmentQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        DefaultSubmissionSegmentQuantityRangeRule rule = new DefaultSubmissionSegmentQuantityRangeRule(64, 86400);
        DefaultSubmissionSegment item = DefaultSubmissionSegments.newDefaultSubmissionSegment("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
