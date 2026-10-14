package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationScheduleBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        AllocationScheduleBudgetRangeRule rule = new AllocationScheduleBudgetRangeRule(1.4, 1094.9);
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("x", "y");
        item.setBudget(1096.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
