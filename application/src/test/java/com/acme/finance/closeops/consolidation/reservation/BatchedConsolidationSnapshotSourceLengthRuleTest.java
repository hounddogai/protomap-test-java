package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedConsolidationSnapshotSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        BatchedConsolidationSnapshotSourceLengthRule rule = new BatchedConsolidationSnapshotSourceLengthRule(1000);
        BatchedConsolidationSnapshot item = BatchedConsolidationSnapshots.newBatchedConsolidationSnapshot("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
