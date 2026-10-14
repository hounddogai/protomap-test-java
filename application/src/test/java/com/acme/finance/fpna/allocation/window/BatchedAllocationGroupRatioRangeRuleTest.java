package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAllocationGroupRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        BatchedAllocationGroupRatioRangeRule rule = new BatchedAllocationGroupRatioRangeRule(1.9, 4962.2);
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("x", "y");
        item.setRatio(4963.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
