package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanSegmentRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        HeadcountPlanSegmentRequiredEntityCodeRule rule = new HeadcountPlanSegmentRequiredEntityCodeRule("headcount plan segment needs this field");
        HeadcountPlanSegment item = HeadcountPlanSegments.newHeadcountPlanSegment("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
