package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachBatchStore store = LimitBreachBatchStores.newMemoryLimitBreachBatchStore();
        LimitBreachBatch item = LimitBreachBatches.newLimitBreachBatch("code-272", "name-186");
        store.save(item);
        LimitBreachBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
