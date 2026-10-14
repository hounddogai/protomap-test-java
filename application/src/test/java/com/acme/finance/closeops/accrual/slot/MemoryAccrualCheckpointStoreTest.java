package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualCheckpointStore store = AccrualCheckpointStores.newMemoryAccrualCheckpointStore();
        AccrualCheckpoint item = AccrualCheckpoints.newAccrualCheckpoint("code-790", "name-158");
        store.save(item);
        AccrualCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
