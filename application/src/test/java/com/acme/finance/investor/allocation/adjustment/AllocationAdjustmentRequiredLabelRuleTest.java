package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationAdjustmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AllocationAdjustmentRequiredLabelRule rule = new AllocationAdjustmentRequiredLabelRule("allocation adjustment needs this field");
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
