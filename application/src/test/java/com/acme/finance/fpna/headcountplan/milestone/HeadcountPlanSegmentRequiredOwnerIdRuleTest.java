package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanSegmentRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        HeadcountPlanSegmentRequiredOwnerIdRule rule = new HeadcountPlanSegmentRequiredOwnerIdRule("headcount plan segment needs this field");
        HeadcountPlanSegment item = HeadcountPlanSegments.newHeadcountPlanSegment("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
