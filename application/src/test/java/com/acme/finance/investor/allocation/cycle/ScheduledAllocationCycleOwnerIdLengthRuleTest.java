package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAllocationCycleOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        ScheduledAllocationCycleOwnerIdLengthRule rule = new ScheduledAllocationCycleOwnerIdLengthRule(255);
        ScheduledAllocationCycle item = ScheduledAllocationCycles.newScheduledAllocationCycle("x", "y");
        item.setOwnerId("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
