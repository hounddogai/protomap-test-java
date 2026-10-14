package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryScheduleBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryScheduleBatchStore store = PrimaryScheduleBatchStores.newMemoryPrimaryScheduleBatchStore();
        PrimaryScheduleBatch item = PrimaryScheduleBatches.newPrimaryScheduleBatch("code-936", "title-282");
        store.save(item);
        PrimaryScheduleBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
