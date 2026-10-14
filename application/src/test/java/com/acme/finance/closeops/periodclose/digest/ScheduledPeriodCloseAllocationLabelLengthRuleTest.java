package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPeriodCloseAllocationLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScheduledPeriodCloseAllocationLabelLengthRule rule = new ScheduledPeriodCloseAllocationLabelLengthRule(64);
        ScheduledPeriodCloseAllocation item = ScheduledPeriodCloseAllocations.newScheduledPeriodCloseAllocation("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
