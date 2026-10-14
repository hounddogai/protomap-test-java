package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingBatchStore store = FilingBatchStores.newMemoryFilingBatchStore();
        FilingBatch item = FilingBatches.newFilingBatch("code-866", "label-346");
        store.save(item);
        FilingBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
