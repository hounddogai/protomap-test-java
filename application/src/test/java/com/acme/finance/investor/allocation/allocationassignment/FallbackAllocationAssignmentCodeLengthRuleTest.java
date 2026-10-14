package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackAllocationAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackAllocationAssignmentCodeLengthRule rule = new FallbackAllocationAssignmentCodeLengthRule(3600);
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
