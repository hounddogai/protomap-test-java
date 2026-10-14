package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationEstimateRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AllocationEstimateRequiredNameRule rule = new AllocationEstimateRequiredNameRule("allocation estimate needs a value");
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
