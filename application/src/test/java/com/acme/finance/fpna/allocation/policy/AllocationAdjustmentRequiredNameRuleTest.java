package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationAdjustmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AllocationAdjustmentRequiredNameRule rule = new AllocationAdjustmentRequiredNameRule("allocation adjustment needs a value");
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
