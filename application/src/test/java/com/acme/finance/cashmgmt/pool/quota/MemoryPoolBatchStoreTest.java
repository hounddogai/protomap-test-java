package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolBatchStore store = PoolBatchStores.newMemoryPoolBatchStore();
        PoolBatch item = PoolBatches.newPoolBatch("code-870", "label-275");
        store.save(item);
        PoolBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
