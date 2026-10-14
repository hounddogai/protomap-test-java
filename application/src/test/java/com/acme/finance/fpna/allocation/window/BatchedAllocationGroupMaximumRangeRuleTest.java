package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAllocationGroupMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        BatchedAllocationGroupMaximumRangeRule rule = new BatchedAllocationGroupMaximumRangeRule(4.6, 637.3);
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("x", "y");
        item.setMaximum(638.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
