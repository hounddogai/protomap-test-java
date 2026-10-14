package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationEstimateRequiredCodeRule rule = new AllocationEstimateRequiredCodeRule("allocation estimate needs this field");
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
