package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualAllocationBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        AccrualAllocationBatchSizeRangeRule rule = new AccrualAllocationBatchSizeRangeRule(16, 255);
        AccrualAllocation item = AccrualAllocations.newAccrualAllocation("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
