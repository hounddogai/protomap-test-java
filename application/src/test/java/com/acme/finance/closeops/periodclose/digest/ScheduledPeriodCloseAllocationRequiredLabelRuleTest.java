package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPeriodCloseAllocationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledPeriodCloseAllocationRequiredLabelRule rule = new ScheduledPeriodCloseAllocationRequiredLabelRule("scheduled period close allocation needs a value");
        ScheduledPeriodCloseAllocation item = ScheduledPeriodCloseAllocations.newScheduledPeriodCloseAllocation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
