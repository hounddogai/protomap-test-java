package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleAllocationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduleAllocationRequiredLabelRule rule = new ScheduleAllocationRequiredLabelRule("schedule allocation needs this field");
        ScheduleAllocation item = ScheduleAllocations.newScheduleAllocation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
