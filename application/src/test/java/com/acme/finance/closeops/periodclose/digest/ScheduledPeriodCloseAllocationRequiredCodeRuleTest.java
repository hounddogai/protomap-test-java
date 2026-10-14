package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPeriodCloseAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledPeriodCloseAllocationRequiredCodeRule rule = new ScheduledPeriodCloseAllocationRequiredCodeRule("scheduled period close allocation needs this field");
        ScheduledPeriodCloseAllocation item = ScheduledPeriodCloseAllocations.newScheduledPeriodCloseAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
