package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceSnapshotStore store = StandalonePriceSnapshotStores.newMemoryStandalonePriceSnapshotStore();
        StandalonePriceSnapshot item = StandalonePriceSnapshots.newStandalonePriceSnapshot("code-858", "label-44");
        store.save(item);
        StandalonePriceSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
