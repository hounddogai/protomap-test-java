package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationEstimateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AllocationEstimateNameLengthRule rule = new AllocationEstimateNameLengthRule(32);
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
