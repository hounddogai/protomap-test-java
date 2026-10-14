package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultReconciliationSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultReconciliationSnapshotStore store = DefaultReconciliationSnapshotStores.newMemoryDefaultReconciliationSnapshotStore();
        DefaultReconciliationSnapshot item = DefaultReconciliationSnapshots.newDefaultReconciliationSnapshot("code-852", "title-808");
        store.save(item);
        DefaultReconciliationSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
