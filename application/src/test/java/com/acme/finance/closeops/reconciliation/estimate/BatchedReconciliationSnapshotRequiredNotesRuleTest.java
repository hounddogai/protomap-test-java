package com.acme.finance.closeops.reconciliation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationSnapshotRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        BatchedReconciliationSnapshotRequiredNotesRule rule = new BatchedReconciliationSnapshotRequiredNotesRule("batched reconciliation snapshot needs this field");
        BatchedReconciliationSnapshot item = BatchedReconciliationSnapshots.newBatchedReconciliationSnapshot("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
