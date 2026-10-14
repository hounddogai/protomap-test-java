package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationBatchStore store = ReconciliationBatchStores.newMemoryReconciliationBatchStore();
        ReconciliationBatch item = ReconciliationBatches.newReconciliationBatch("code-705", "title-199");
        store.save(item);
        ReconciliationBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
