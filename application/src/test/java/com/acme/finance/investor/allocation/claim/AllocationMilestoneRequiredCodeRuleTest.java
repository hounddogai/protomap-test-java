package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationMilestoneRequiredCodeRule rule = new AllocationMilestoneRequiredCodeRule("allocation milestone needs a value");
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
