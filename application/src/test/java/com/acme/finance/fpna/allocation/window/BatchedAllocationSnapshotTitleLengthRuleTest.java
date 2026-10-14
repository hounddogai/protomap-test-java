package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAllocationSnapshotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        BatchedAllocationSnapshotTitleLengthRule rule = new BatchedAllocationSnapshotTitleLengthRule(80);
        BatchedAllocationSnapshot item = BatchedAllocationSnapshots.newBatchedAllocationSnapshot("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
