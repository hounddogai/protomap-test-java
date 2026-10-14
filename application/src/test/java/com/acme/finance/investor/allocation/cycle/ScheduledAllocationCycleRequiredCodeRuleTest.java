package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAllocationCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledAllocationCycleRequiredCodeRule rule = new ScheduledAllocationCycleRequiredCodeRule("scheduled allocation cycle needs an entry");
        ScheduledAllocationCycle item = ScheduledAllocationCycles.newScheduledAllocationCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
