package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralSnapshotStore store = DeferralSnapshotStores.newMemoryDeferralSnapshotStore();
        DeferralSnapshot item = DeferralSnapshots.newDeferralSnapshot("code-859", "title-383");
        store.save(item);
        DeferralSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
