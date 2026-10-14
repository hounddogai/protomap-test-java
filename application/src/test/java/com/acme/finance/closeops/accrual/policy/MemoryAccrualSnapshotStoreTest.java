package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualSnapshotStore store = AccrualSnapshotStores.newMemoryAccrualSnapshotStore();
        AccrualSnapshot item = AccrualSnapshots.newAccrualSnapshot("code-735", "label-96");
        store.save(item);
        AccrualSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
