package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientFundBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientFundBatchStore store = LenientFundBatchStores.newMemoryLenientFundBatchStore();
        LenientFundBatch item = LenientFundBatches.newLenientFundBatch("code-982", "name-594");
        store.save(item);
        LenientFundBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
