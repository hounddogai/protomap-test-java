package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedBillingCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedBillingCheckpointStore store = BatchedBillingCheckpointStores.newMemoryBatchedBillingCheckpointStore();
        BatchedBillingCheckpoint item = BatchedBillingCheckpoints.newBatchedBillingCheckpoint("code-216", "name-125");
        store.save(item);
        BatchedBillingCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
