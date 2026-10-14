package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationEstimateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AllocationEstimateNameLengthRule rule = new AllocationEstimateNameLengthRule(86400);
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
