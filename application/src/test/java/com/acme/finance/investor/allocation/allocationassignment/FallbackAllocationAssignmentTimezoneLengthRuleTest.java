package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackAllocationAssignmentTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        FallbackAllocationAssignmentTimezoneLengthRule rule = new FallbackAllocationAssignmentTimezoneLengthRule(32);
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("x", "y");
        item.setTimezone("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
