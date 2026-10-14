package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackAllocationAssignmentRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        FallbackAllocationAssignmentRetriesRangeRule rule = new FallbackAllocationAssignmentRetriesRangeRule(86400, 86400);
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
