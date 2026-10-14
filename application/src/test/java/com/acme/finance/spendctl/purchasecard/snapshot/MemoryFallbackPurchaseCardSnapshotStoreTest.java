package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackPurchaseCardSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackPurchaseCardSnapshotStore store = FallbackPurchaseCardSnapshotStores.newMemoryFallbackPurchaseCardSnapshotStore();
        FallbackPurchaseCardSnapshot item = FallbackPurchaseCardSnapshots.newFallbackPurchaseCardSnapshot("code-394", "label-153");
        store.save(item);
        FallbackPurchaseCardSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
