package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMilestoneTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        AllocationMilestoneTimezoneLengthRule rule = new AllocationMilestoneTimezoneLengthRule(255);
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("x", "y");
        item.setTimezone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
