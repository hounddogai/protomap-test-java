package com.acme.finance.leasing.renewal.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingRenewalCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingRenewalCheckpointStore store = PendingRenewalCheckpointStores.newMemoryPendingRenewalCheckpointStore();
        PendingRenewalCheckpoint item = PendingRenewalCheckpoints.newPendingRenewalCheckpoint("code-431", "name-786");
        store.save(item);
        PendingRenewalCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
