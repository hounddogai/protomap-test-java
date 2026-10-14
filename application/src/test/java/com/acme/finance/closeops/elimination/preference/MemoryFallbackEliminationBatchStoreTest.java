package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackEliminationBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackEliminationBatchStore store = FallbackEliminationBatchStores.newMemoryFallbackEliminationBatchStore();
        FallbackEliminationBatch item = FallbackEliminationBatches.newFallbackEliminationBatch("code-707", "title-206");
        store.save(item);
        FallbackEliminationBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
