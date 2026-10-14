package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAssignmentApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        AllocationAssignmentApprovalLimitRangeRule rule = new AllocationAssignmentApprovalLimitRangeRule(7.2, 166.8);
        AllocationAssignment item = AllocationAssignments.newAllocationAssignment("x", "y");
        item.setApprovalLimit(168.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
