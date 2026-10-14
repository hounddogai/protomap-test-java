package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationScheduleBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        AllocationScheduleBatchSizeRangeRule rule = new AllocationScheduleBatchSizeRangeRule(64, 120);
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
