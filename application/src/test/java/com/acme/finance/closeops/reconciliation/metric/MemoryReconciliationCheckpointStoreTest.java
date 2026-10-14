package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationCheckpointStore store = ReconciliationCheckpointStores.newMemoryReconciliationCheckpointStore();
        ReconciliationCheckpoint item = ReconciliationCheckpoints.newReconciliationCheckpoint("code-262", "name-452");
        store.save(item);
        ReconciliationCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
