package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationEstimateCodeLengthRule rule = new AllocationEstimateCodeLengthRule(255);
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
