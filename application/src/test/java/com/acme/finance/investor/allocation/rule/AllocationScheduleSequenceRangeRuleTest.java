package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationScheduleSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AllocationScheduleSequenceRangeRule rule = new AllocationScheduleSequenceRangeRule(1000, 3600);
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
