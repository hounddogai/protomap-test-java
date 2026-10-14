package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationScoreSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        AllocationScoreSegmentLengthRule rule = new AllocationScoreSegmentLengthRule(32);
        AllocationScore item = AllocationScores.newAllocationScore("x", "y");
        item.setSegment("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
