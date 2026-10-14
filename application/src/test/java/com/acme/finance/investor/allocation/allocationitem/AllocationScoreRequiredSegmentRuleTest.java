package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationScoreRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        AllocationScoreRequiredSegmentRule rule = new AllocationScoreRequiredSegmentRule("allocation score needs this field");
        AllocationScore item = AllocationScores.newAllocationScore("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
