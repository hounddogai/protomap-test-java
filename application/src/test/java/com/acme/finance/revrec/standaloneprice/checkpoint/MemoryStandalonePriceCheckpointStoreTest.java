package com.acme.finance.revrec.standaloneprice.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceCheckpointStore store = StandalonePriceCheckpointStores.newMemoryStandalonePriceCheckpointStore();
        StandalonePriceCheckpoint item = StandalonePriceCheckpoints.newStandalonePriceCheckpoint("code-388", "name-582");
        store.save(item);
        StandalonePriceCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
