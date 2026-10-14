package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleBatchStore store = ScheduleBatchStores.newMemoryScheduleBatchStore();
        ScheduleBatch item = ScheduleBatches.newScheduleBatch("code-266", "label-1");
        store.save(item);
        ScheduleBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
