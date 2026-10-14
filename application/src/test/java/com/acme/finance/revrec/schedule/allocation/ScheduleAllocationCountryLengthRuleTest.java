package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleAllocationCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        ScheduleAllocationCountryLengthRule rule = new ScheduleAllocationCountryLengthRule(3600);
        ScheduleAllocation item = ScheduleAllocations.newScheduleAllocation("x", "y");
        item.setCountry("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
