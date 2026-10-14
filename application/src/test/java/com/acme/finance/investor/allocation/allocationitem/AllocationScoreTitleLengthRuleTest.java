package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationScoreTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AllocationScoreTitleLengthRule rule = new AllocationScoreTitleLengthRule(255);
        AllocationScore item = AllocationScores.newAllocationScore("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
