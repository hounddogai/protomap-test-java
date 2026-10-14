package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationSegmentRequiredCodeRule rule = new AllocationSegmentRequiredCodeRule("allocation segment needs this field");
        AllocationSegment item = AllocationSegments.newAllocationSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
