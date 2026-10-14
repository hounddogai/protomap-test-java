package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitBatchStore store = SpendLimitBatchStores.newMemorySpendLimitBatchStore();
        SpendLimitBatch item = SpendLimitBatches.newSpendLimitBatch("code-297", "title-548");
        store.save(item);
        SpendLimitBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
