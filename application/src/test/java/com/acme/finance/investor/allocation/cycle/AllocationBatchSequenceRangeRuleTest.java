package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationBatchSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AllocationBatchSequenceRangeRule rule = new AllocationBatchSequenceRangeRule(64, 3600);
        AllocationBatch item = AllocationBatches.newAllocationBatch("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
