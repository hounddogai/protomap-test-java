package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationCycleSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        AllocationCycleSummaryLengthRule rule = new AllocationCycleSummaryLengthRule(80);
        AllocationCycle item = AllocationCycles.newAllocationCycle("x", "y");
        item.setSummary("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
