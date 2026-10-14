package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationCycleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AllocationCycleTitleLengthRule rule = new AllocationCycleTitleLengthRule(120);
        AllocationCycle item = AllocationCycles.newAllocationCycle("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
