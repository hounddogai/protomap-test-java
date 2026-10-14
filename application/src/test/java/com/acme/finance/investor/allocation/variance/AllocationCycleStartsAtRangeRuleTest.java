package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationCycleStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        AllocationCycleStartsAtRangeRule rule = new AllocationCycleStartsAtRangeRule(80, 80);
        AllocationCycle item = AllocationCycles.newAllocationCycle("x", "y");
        item.setStartsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
