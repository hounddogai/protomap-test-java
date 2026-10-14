package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedTaxReturnBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedTaxReturnBatchStore store = CappedTaxReturnBatchStores.newMemoryCappedTaxReturnBatchStore();
        CappedTaxReturnBatch item = CappedTaxReturnBatches.newCappedTaxReturnBatch("code-547", "label-658");
        store.save(item);
        CappedTaxReturnBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
