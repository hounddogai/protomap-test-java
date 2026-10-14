package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationEstimateBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        AllocationEstimateBatchSizeRangeRule rule = new AllocationEstimateBatchSizeRangeRule(32, 64);
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("x", "y");
        item.setBatchSize(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
