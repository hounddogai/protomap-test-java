package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualPurchaseCardCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualPurchaseCardCheckpointStore store = ManualPurchaseCardCheckpointStores.newMemoryManualPurchaseCardCheckpointStore();
        ManualPurchaseCardCheckpoint item = ManualPurchaseCardCheckpoints.newManualPurchaseCardCheckpoint("code-267", "title-897");
        store.save(item);
        ManualPurchaseCardCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
