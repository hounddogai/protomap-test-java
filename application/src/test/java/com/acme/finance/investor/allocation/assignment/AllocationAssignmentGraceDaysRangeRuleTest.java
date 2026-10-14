package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAssignmentGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        AllocationAssignmentGraceDaysRangeRule rule = new AllocationAssignmentGraceDaysRangeRule(80, 3600);
        AllocationAssignment item = AllocationAssignments.newAllocationAssignment("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
