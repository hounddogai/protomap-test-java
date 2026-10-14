package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallBatchStore store = CapitalCallBatchStores.newMemoryCapitalCallBatchStore();
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("code-94", "title-177");
        store.save(item);
        CapitalCallBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
