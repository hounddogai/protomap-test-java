package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedReconciliationRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedReconciliationRequestStore store = BatchedReconciliationRequestStores.newMemoryBatchedReconciliationRequestStore();
        BatchedReconciliationRequest item = BatchedReconciliationRequests.newBatchedReconciliationRequest("code-898", "name-425");
        store.save(item);
        BatchedReconciliationRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
