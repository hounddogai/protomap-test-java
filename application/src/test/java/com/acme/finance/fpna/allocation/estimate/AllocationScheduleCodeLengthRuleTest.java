package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationScheduleCodeLengthRule rule = new AllocationScheduleCodeLengthRule(64);
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
