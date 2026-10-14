package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMilestoneRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        AllocationMilestoneRequiredRegionRule rule = new AllocationMilestoneRequiredRegionRule("allocation milestone needs a value");
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
