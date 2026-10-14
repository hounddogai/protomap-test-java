package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalPurchaseCardCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalPurchaseCardCheckpointStore store = SeasonalPurchaseCardCheckpointStores.newMemorySeasonalPurchaseCardCheckpointStore();
        SeasonalPurchaseCardCheckpoint item = SeasonalPurchaseCardCheckpoints.newSeasonalPurchaseCardCheckpoint("code-67", "title-261");
        store.save(item);
        SeasonalPurchaseCardCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
