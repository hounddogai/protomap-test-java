package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictPeriodCloseBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictPeriodCloseBatchStore store = StrictPeriodCloseBatchStores.newMemoryStrictPeriodCloseBatchStore();
        StrictPeriodCloseBatch item = StrictPeriodCloseBatches.newStrictPeriodCloseBatch("code-604", "name-941");
        store.save(item);
        StrictPeriodCloseBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
