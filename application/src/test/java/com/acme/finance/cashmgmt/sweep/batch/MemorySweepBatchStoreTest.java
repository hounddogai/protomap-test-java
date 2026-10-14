package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepBatchStore store = SweepBatchStores.newMemorySweepBatchStore();
        SweepBatch item = SweepBatches.newSweepBatch("code-781", "name-569");
        store.save(item);
        SweepBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
