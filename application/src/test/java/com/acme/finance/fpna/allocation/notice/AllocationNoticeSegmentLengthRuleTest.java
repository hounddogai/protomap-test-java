package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationNoticeSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        AllocationNoticeSegmentLengthRule rule = new AllocationNoticeSegmentLengthRule(3600);
        AllocationNotice item = AllocationNotices.newAllocationNotice("x", "y");
        item.setSegment("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
