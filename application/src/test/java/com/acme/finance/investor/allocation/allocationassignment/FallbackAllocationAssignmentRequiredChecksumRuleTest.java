package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackAllocationAssignmentRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        FallbackAllocationAssignmentRequiredChecksumRule rule = new FallbackAllocationAssignmentRequiredChecksumRule("fallback allocation assignment needs an entry");
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
