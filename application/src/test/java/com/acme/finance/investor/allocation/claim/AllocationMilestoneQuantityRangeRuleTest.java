package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationMilestoneQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        AllocationMilestoneQuantityRangeRule rule = new AllocationMilestoneQuantityRangeRule(80, 80);
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("x", "y");
        item.setQuantity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
