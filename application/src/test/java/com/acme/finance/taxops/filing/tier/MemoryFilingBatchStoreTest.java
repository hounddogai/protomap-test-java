package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingBatchStore store = FilingBatchStores.newMemoryFilingBatchStore();
        FilingBatch item = FilingBatches.newFilingBatch("code-745", "name-150");
        store.save(item);
        FilingBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
