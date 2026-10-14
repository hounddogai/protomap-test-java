package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedFilingBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedFilingBaselineStore store = BatchedFilingBaselineStores.newMemoryBatchedFilingBaselineStore();
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("code-727", "name-542");
        store.save(item);
        BatchedFilingBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
