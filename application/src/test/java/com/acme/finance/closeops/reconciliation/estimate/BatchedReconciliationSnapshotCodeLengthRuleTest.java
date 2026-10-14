package com.acme.finance.closeops.reconciliation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedReconciliationSnapshotCodeLengthRule rule = new BatchedReconciliationSnapshotCodeLengthRule(32);
        BatchedReconciliationSnapshot item = BatchedReconciliationSnapshots.newBatchedReconciliationSnapshot("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
