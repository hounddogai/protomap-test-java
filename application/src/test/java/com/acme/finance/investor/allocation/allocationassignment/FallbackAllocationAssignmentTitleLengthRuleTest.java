package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackAllocationAssignmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FallbackAllocationAssignmentTitleLengthRule rule = new FallbackAllocationAssignmentTitleLengthRule(120);
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
