package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationAdjustmentRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        AllocationAdjustmentRequiredTimezoneRule rule = new AllocationAdjustmentRequiredTimezoneRule("allocation adjustment needs this field");
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
