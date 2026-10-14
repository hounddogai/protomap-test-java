package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMilestoneRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        AllocationMilestoneRegionLengthRule rule = new AllocationMilestoneRegionLengthRule(64);
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("x", "y");
        item.setRegion("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
