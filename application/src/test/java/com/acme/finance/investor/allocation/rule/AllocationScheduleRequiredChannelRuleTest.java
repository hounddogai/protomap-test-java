package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationScheduleRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        AllocationScheduleRequiredChannelRule rule = new AllocationScheduleRequiredChannelRule("allocation schedule needs this field");
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
