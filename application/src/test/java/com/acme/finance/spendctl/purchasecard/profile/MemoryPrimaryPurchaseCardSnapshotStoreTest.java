package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryPurchaseCardSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryPurchaseCardSnapshotStore store = PrimaryPurchaseCardSnapshotStores.newMemoryPrimaryPurchaseCardSnapshotStore();
        PrimaryPurchaseCardSnapshot item = PrimaryPurchaseCardSnapshots.newPrimaryPurchaseCardSnapshot("code-462", "name-265");
        store.save(item);
        PrimaryPurchaseCardSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
