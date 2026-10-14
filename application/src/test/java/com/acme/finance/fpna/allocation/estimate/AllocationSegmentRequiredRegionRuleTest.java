package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationSegmentRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        AllocationSegmentRequiredRegionRule rule = new AllocationSegmentRequiredRegionRule("allocation segment needs this field");
        AllocationSegment item = AllocationSegments.newAllocationSegment("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
