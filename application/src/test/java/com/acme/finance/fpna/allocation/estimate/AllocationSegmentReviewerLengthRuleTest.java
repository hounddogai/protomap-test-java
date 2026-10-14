package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationSegmentReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        AllocationSegmentReviewerLengthRule rule = new AllocationSegmentReviewerLengthRule(86400);
        AllocationSegment item = AllocationSegments.newAllocationSegment("x", "y");
        item.setReviewer("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
