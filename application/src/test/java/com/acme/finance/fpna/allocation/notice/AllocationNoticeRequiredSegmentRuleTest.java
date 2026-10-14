package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationNoticeRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        AllocationNoticeRequiredSegmentRule rule = new AllocationNoticeRequiredSegmentRule("allocation notice needs this field");
        AllocationNotice item = AllocationNotices.newAllocationNotice("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
