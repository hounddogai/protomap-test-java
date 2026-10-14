package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingCheckpointStore store = WithholdingCheckpointStores.newMemoryWithholdingCheckpointStore();
        WithholdingCheckpoint item = WithholdingCheckpoints.newWithholdingCheckpoint("code-400", "name-62");
        store.save(item);
        WithholdingCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
