package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAllocationEntryEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        BatchedAllocationEntryEndsAtRangeRule rule = new BatchedAllocationEntryEndsAtRangeRule(80, 255);
        BatchedAllocationEntry item = BatchedAllocationEntries.newBatchedAllocationEntry("x", "y");
        item.setEndsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
