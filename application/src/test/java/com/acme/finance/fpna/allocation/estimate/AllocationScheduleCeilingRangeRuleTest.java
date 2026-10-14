package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationScheduleCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        AllocationScheduleCeilingRangeRule rule = new AllocationScheduleCeilingRangeRule(4.5, 2534.1);
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("x", "y");
        item.setCeiling(2535.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
