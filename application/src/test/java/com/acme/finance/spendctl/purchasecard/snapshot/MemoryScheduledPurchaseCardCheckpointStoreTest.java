package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledPurchaseCardCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledPurchaseCardCheckpointStore store = ScheduledPurchaseCardCheckpointStores.newMemoryScheduledPurchaseCardCheckpointStore();
        ScheduledPurchaseCardCheckpoint item = ScheduledPurchaseCardCheckpoints.newScheduledPurchaseCardCheckpoint("code-793", "label-171");
        store.save(item);
        ScheduledPurchaseCardCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
