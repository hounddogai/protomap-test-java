package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationVarianceBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        AllocationVarianceBatchSizeRangeRule rule = new AllocationVarianceBatchSizeRangeRule(16, 120);
        AllocationVariance item = AllocationVariances.newAllocationVariance("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
