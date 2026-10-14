package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedEliminationCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedEliminationCheckpointStore store = CappedEliminationCheckpointStores.newMemoryCappedEliminationCheckpointStore();
        CappedEliminationCheckpoint item = CappedEliminationCheckpoints.newCappedEliminationCheckpoint("code-517", "label-722");
        store.save(item);
        CappedEliminationCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
