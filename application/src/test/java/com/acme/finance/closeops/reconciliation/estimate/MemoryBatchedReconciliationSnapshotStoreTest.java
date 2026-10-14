package com.acme.finance.closeops.reconciliation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedReconciliationSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedReconciliationSnapshotStore store = BatchedReconciliationSnapshotStores.newMemoryBatchedReconciliationSnapshotStore();
        BatchedReconciliationSnapshot item = BatchedReconciliationSnapshots.newBatchedReconciliationSnapshot("code-809", "name-387");
        store.save(item);
        BatchedReconciliationSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
