package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseBatchStore store = PeriodCloseBatchStores.newMemoryPeriodCloseBatchStore();
        PeriodCloseBatch item = PeriodCloseBatches.newPeriodCloseBatch("code-400", "name-164");
        store.save(item);
        PeriodCloseBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
