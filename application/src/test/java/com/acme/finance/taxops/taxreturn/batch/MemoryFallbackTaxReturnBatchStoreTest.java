package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackTaxReturnBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackTaxReturnBatchStore store = FallbackTaxReturnBatchStores.newMemoryFallbackTaxReturnBatchStore();
        FallbackTaxReturnBatch item = FallbackTaxReturnBatches.newFallbackTaxReturnBatch("code-404", "title-600");
        store.save(item);
        FallbackTaxReturnBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
