package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveEliminationCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveEliminationCheckpointStore store = AdaptiveEliminationCheckpointStores.newMemoryAdaptiveEliminationCheckpointStore();
        AdaptiveEliminationCheckpoint item = AdaptiveEliminationCheckpoints.newAdaptiveEliminationCheckpoint("code-734", "label-81");
        store.save(item);
        AdaptiveEliminationCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
