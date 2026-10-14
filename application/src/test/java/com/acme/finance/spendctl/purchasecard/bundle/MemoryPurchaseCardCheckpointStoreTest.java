package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardCheckpointStore store = PurchaseCardCheckpointStores.newMemoryPurchaseCardCheckpointStore();
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("code-492", "title-890");
        store.save(item);
        PurchaseCardCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
