package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAllocationCycleRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        ScheduledAllocationCycleRequiredOwnerIdRule rule = new ScheduledAllocationCycleRequiredOwnerIdRule("scheduled allocation cycle needs an entry");
        ScheduledAllocationCycle item = ScheduledAllocationCycles.newScheduledAllocationCycle("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
