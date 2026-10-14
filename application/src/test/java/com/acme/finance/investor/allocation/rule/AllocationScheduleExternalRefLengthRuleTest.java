package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationScheduleExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        AllocationScheduleExternalRefLengthRule rule = new AllocationScheduleExternalRefLengthRule(86400);
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("x", "y");
        item.setExternalRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
