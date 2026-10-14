package com.acme.finance.cashmgmt.pool.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPoolSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPoolSlotStore store = BatchedPoolSlotStores.newMemoryBatchedPoolSlotStore();
        BatchedPoolSlot item = BatchedPoolSlots.newBatchedPoolSlot("code-605", "label-86");
        store.save(item);
        BatchedPoolSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
