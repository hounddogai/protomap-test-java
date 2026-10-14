package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationAssignmentCodeLengthRule rule = new AllocationAssignmentCodeLengthRule(80);
        AllocationAssignment item = AllocationAssignments.newAllocationAssignment("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
