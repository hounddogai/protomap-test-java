package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedNavCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedNavCheckpointStore store = WeightedNavCheckpointStores.newMemoryWeightedNavCheckpointStore();
        WeightedNavCheckpoint item = WeightedNavCheckpoints.newWeightedNavCheckpoint("code-157", "label-98");
        store.save(item);
        WeightedNavCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
