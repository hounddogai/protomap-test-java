package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalCashPositionSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalCashPositionSnapshotStore store = GlobalCashPositionSnapshotStores.newMemoryGlobalCashPositionSnapshotStore();
        GlobalCashPositionSnapshot item = GlobalCashPositionSnapshots.newGlobalCashPositionSnapshot("code-938", "name-934");
        store.save(item);
        GlobalCashPositionSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
