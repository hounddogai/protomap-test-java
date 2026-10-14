package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedConsolidationSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedConsolidationSnapshotCodeLengthRule rule = new BatchedConsolidationSnapshotCodeLengthRule(16);
        BatchedConsolidationSnapshot item = BatchedConsolidationSnapshots.newBatchedConsolidationSnapshot("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
